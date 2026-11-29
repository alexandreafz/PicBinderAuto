package com.alexandre.digitalizarauto

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.graphics.Rect
import android.os.Handler
import android.os.Looper
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import android.widget.Toast

/**
 * Serviço de acessibilidade: na tela de revisão do scanner de documentos do
 * Google (aberto pelo PicBinder), toca em "Adicionar página" depois do
 * intervalo escolhido, até chegar ao número de páginas. Só age com a
 * automação ligada no app; só recebe eventos do Google Play services
 * (ver res/xml/servico.xml).
 */
class ServicoDigitalizar : AccessibilityService() {

    private val handler = Handler(Looper.getMainLooper())
    private var agendado = false
    /** Total de páginas quando pedimos a última página nova (evita tocar duas vezes). */
    private var pedidoEm = -1

    private val adicionar = listOf("Adicionar página", "Add page", "Agregar página",
        "Ajouter une page", "Seite hinzufügen")
    private val avancar = listOf("Avançar", "Next", "Siguiente", "Suivant", "Weiter")
    private val total = Regex("""(?:Página|Page|Seite)\s+\d+\s+(?:de|of|von|sur)\s+(\d+)""",
        RegexOption.IGNORE_CASE)

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (!Config.ligado(this) || agendado) return
        val raiz = rootInActiveWindow ?: return
        if (raiz.packageName?.toString() != "com.google.android.gms") return
        val n = totalDePaginas(raiz) ?: return   // não é a tela de revisão
        val alvo = Config.alvo(this)
        if (n >= alvo) {
            terminar(getString(R.string.fim_alvo, n), raiz)
            return
        }
        if (n == pedidoEm) return                 // ainda esperando a página nova
        val botao = achar(raiz, adicionar)
        if (botao == null) {
            terminar(getString(R.string.fim_limite, n), raiz)
            return
        }
        agendado = true
        handler.postDelayed({
            agendado = false
            if (!Config.ligado(this)) return@postDelayed
            val r = rootInActiveWindow ?: return@postDelayed
            if (totalDePaginas(r) != n) return@postDelayed
            val b = achar(r, adicionar) ?: return@postDelayed
            pedidoEm = n
            tocar(b)
        }, Config.intervalo(this) * 1000L + 400)
    }

    private fun terminar(msg: String, raiz: AccessibilityNodeInfo) {
        Config.ligar(this, false)
        pedidoEm = -1
        if (Config.avancar(this)) achar(raiz, avancar)?.let { tocar(it) }
        Toast.makeText(this, "Digitalizar Auto: $msg", Toast.LENGTH_LONG).show()
    }

    private fun totalDePaginas(raiz: AccessibilityNodeInfo): Int? {
        var achado: Int? = null
        percorrer(raiz) { n ->
            val t = (n.contentDescription ?: n.text)?.toString() ?: return@percorrer false
            val m = total.find(t) ?: return@percorrer false
            achado = m.groupValues[1].toIntOrNull()
            true
        }
        return achado
    }

    private fun achar(raiz: AccessibilityNodeInfo, rotulos: List<String>): AccessibilityNodeInfo? {
        var achado: AccessibilityNodeInfo? = null
        percorrer(raiz) { n ->
            val t = (n.contentDescription ?: n.text)?.toString() ?: return@percorrer false
            if (n.isVisibleToUser && rotulos.any { t.startsWith(it) }) {
                achado = n; true
            } else false
        }
        return achado
    }

    /** Percorre a árvore até [f] devolver true. */
    private fun percorrer(n: AccessibilityNodeInfo, f: (AccessibilityNodeInfo) -> Boolean): Boolean {
        if (f(n)) return true
        for (i in 0 until n.childCount) {
            val c = n.getChild(i) ?: continue
            if (percorrer(c, f)) return true
        }
        return false
    }

    /** Clique pelo nó (ou o pai clicável); se não der, um toque no centro dele. */
    private fun tocar(n: AccessibilityNodeInfo) {
        var c: AccessibilityNodeInfo? = n
        while (c != null && !c.isClickable) c = c.parent
        if (c != null && c.performAction(AccessibilityNodeInfo.ACTION_CLICK)) return
        val r = Rect().also { n.getBoundsInScreen(it) }
        val path = Path().apply { moveTo(r.exactCenterX(), r.exactCenterY()) }
        dispatchGesture(GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(path, 0, 60)).build(), null, null)
    }

    override fun onInterrupt() {}
}

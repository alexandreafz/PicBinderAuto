package com.alexandre.digitalizarauto

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.text.InputType
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

/** Tela principal: páginas, intervalo, "Avançar no fim", ligar o serviço e iniciar.
 *  A engrenagem no alto (como no PicBinder) abre os Ajustes: sobre, licença, versão. */
class MainActivity : Activity() {

    private lateinit var paginas: EditText
    private lateinit var intervalo: EditText
    private lateinit var avancar: CheckBox
    private lateinit var situacao: TextView
    private lateinit var iniciar: Button
    private var dp = 1f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        dp = resources.displayMetrics.density
        val col = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            val m = px(20)
            setPadding(m, px(8), m, m)
        }

        col.add(texto(getString(R.string.intro), 14f), topo = 0)

        col.add(texto(getString(R.string.paginas_rotulo)))
        paginas = numero(Config.alvo(this)); col.add(paginas, topo = 4)
        col.add(texto(getString(R.string.intervalo_rotulo)))
        intervalo = numero(Config.intervalo(this)); col.add(intervalo, topo = 4)
        avancar = CheckBox(this).apply {
            text = getString(R.string.avancar_rotulo)
            textSize = 15f
            isChecked = Config.avancar(this@MainActivity)
        }
        col.add(avancar, topo = 12)

        col.add(Button(this).apply {
            text = getString(R.string.ligar_servico)
            isAllCaps = false
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
                Toast.makeText(this@MainActivity, R.string.ligar_servico_dica, Toast.LENGTH_LONG).show()
            }
        }, topo = 24)
        iniciar = Button(this).apply {
            isAllCaps = false
            setOnClickListener { alternar() }
        }
        col.add(iniciar, topo = 16)
        situacao = texto("", 14f)
        col.add(situacao, topo = 20)
        col.add(texto(getString(R.string.instrucoes), 13f), topo = 20)

        setContentView(ScrollView(this).apply { addView(col) })
    }

    private fun px(v: Int) = (v * dp).toInt()

    /** Adiciona com largura total e margem acima (em dp): evita botões colados. */
    private fun LinearLayout.add(v: View, topo: Int = 16) {
        addView(v, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT).apply { topMargin = px(topo) })
    }

    private fun texto(t: String, tam: Float = 16f) = TextView(this).apply {
        text = t; textSize = tam
    }

    private fun numero(v: Int) = EditText(this).apply {
        inputType = InputType.TYPE_CLASS_NUMBER; setText(v.toString())
    }

    // Engrenagem no canto superior direito (como no PicBinder).
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menu.add(0, 1, 0, R.string.ajustes).setIcon(R.drawable.ic_ajustes)
            .setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == 1) {
            startActivity(Intent(this, AjustesActivity::class.java))
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    override fun onResume() {
        super.onResume()
        atualizar()
    }

    private fun alternar() {
        if (Config.ligado(this)) {
            Config.ligar(this, false)
        } else {
            val alvo = paginas.text.toString().toIntOrNull()?.coerceIn(1, 100) ?: 30
            val seg = intervalo.text.toString().toIntOrNull()?.coerceIn(0, 120) ?: 3
            Config.salvar(this, alvo, seg, avancar.isChecked)
            if (!servicoAtivo()) {
                Toast.makeText(this, R.string.primeiro_servico, Toast.LENGTH_LONG).show()
                return
            }
            Config.ligar(this, true)
            Toast.makeText(this, R.string.ligado_toast, Toast.LENGTH_LONG).show()
        }
        atualizar()
    }

    private fun servicoAtivo(): Boolean {
        val ativos = Settings.Secure.getString(contentResolver,
            Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES) ?: return false
        return ativos.contains("$packageName/") && ativos.contains("ServicoDigitalizar")
    }

    private fun atualizar() {
        val ligado = Config.ligado(this)
        iniciar.text = getString(if (ligado) R.string.parar else R.string.iniciar)
        situacao.text = getString(if (servicoAtivo()) R.string.servico_ligado else R.string.servico_desligado) +
            "\n" + if (ligado) getString(R.string.automacao_ligada, Config.alvo(this), Config.intervalo(this))
            else getString(R.string.automacao_parada)
    }
}

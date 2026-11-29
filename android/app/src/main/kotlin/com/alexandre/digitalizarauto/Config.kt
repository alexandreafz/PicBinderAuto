package com.alexandre.digitalizarauto

import android.content.Context

/** Ajustes do Digitalizar Auto (guardados no celular). */
object Config {
    private fun p(ctx: Context) = ctx.getSharedPreferences("config", Context.MODE_PRIVATE)

    /** Quantas páginas no total. */
    fun alvo(ctx: Context) = p(ctx).getInt("alvo", 30)

    /** Segundos de espera antes de pedir cada nova página (tempo para trocar a folha). */
    fun intervalo(ctx: Context) = p(ctx).getInt("intervalo", 3)

    /** Tocar em "Avançar" ao chegar ao alvo (salva o PDF). */
    fun avancar(ctx: Context) = p(ctx).getBoolean("avancar", false)

    /** Automação ligada (só age com isto ligado e o serviço de acessibilidade ativo). */
    fun ligado(ctx: Context) = p(ctx).getBoolean("ligado", false)

    fun salvar(ctx: Context, alvo: Int, intervalo: Int, avancar: Boolean) {
        p(ctx).edit().putInt("alvo", alvo).putInt("intervalo", intervalo)
            .putBoolean("avancar", avancar).apply()
    }

    fun ligar(ctx: Context, v: Boolean) {
        p(ctx).edit().putBoolean("ligado", v).apply()
    }
}

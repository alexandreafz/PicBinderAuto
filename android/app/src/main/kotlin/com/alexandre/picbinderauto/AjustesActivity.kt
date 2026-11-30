package com.alexandre.picbinderauto

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.graphics.Typeface
import android.net.Uri
import android.os.Bundle
import android.util.TypedValue
import android.view.MenuItem
import android.view.View
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

/** Ajustes (engrenagem): Sobre, Licença, GitHub, Buy Me a Coffee, Fale com o autor, Versão.
 *  No padrão do PicBinder: o e-mail só vai no mailto, não aparece na tela. */
class AjustesActivity : Activity() {

    private var dp = 1f

    private companion object {
        const val AUTOR = "Alexandre Ferreira"
        const val GITHUB = "https://github.com/alexandreafz/alexandreafz"
        const val CAFE = "https://buymeacoffee.com/alexandreafz"
        const val EMAIL = "picbinder.app@gmail.com"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        actionBar?.setDisplayHomeAsUpEnabled(true)
        dp = resources.displayMetrics.density
        val col = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, px(8), 0, px(24))
        }

        title = getString(R.string.ajustes)
        col.addView(secao(getString(R.string.secao_sobre)))
        col.addView(item(getString(R.string.sobre_titulo), getString(R.string.sobre_desc)) { sobre() })
        col.addView(item(getString(R.string.licenca_titulo), getString(R.string.licenca_desc)) { licenca() })
        col.addView(item(getString(R.string.github_titulo), "github.com/alexandreafz/alexandreafz") { abrir(GITHUB) })
        col.addView(item(getString(R.string.cafe_titulo), "buymeacoffee.com/alexandreafz") { abrir(CAFE) })
        col.addView(item(getString(R.string.autor_titulo), AUTOR) { email() })
        col.addView(item(getString(R.string.versao_titulo), versao(), null))

        setContentView(ScrollView(this).apply { addView(col) })
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) { finish(); return true }
        return super.onOptionsItemSelected(item)
    }

    private fun px(v: Int) = (v * dp).toInt()

    private fun versao() = try {
        packageManager.getPackageInfo(packageName, 0).versionName ?: "?"
    } catch (_: Exception) { "?" }

    private fun secao(t: String) = TextView(this).apply {
        text = t
        textSize = 14f
        setTypeface(typeface, Typeface.BOLD)
        setTextColor(0xFF8AB4F8.toInt())
        setPadding(px(20), px(16), px(20), px(8))
    }

    /** Linha com título e descrição; tocável quando [acao] não é nulo. */
    private fun item(titulo: String, descricao: String, acao: (() -> Unit)?): View {
        val linha = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(px(20), px(14), px(20), px(14))
            if (acao != null) {
                isClickable = true
                val v = TypedValue()
                context.theme.resolveAttribute(android.R.attr.selectableItemBackground, v, true)
                setBackgroundResource(v.resourceId)
                setOnClickListener { acao() }
            }
        }
        linha.addView(TextView(this).apply { text = titulo; textSize = 17f })
        linha.addView(TextView(this).apply {
            text = descricao; textSize = 14f; alpha = 0.7f
            setPadding(0, px(2), 0, 0)
        })
        return linha
    }

    private fun abrir(url: String) {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (_: Exception) {
            Toast.makeText(this, url, Toast.LENGTH_LONG).show()
        }
    }

    private fun email() {
        val i = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:$EMAIL"))
            .putExtra(Intent.EXTRA_SUBJECT, "PicBinder Auto ${versao()}")
        try {
            startActivity(i)
        } catch (_: Exception) {
            Toast.makeText(this, R.string.sem_email, Toast.LENGTH_LONG).show()
        }
    }

    private fun sobre() {
        AlertDialog.Builder(this)
            .setTitle("PicBinder Auto ${versao()}")
            .setMessage(getString(R.string.sobre_texto, AUTOR))
            .setPositiveButton(android.R.string.ok, null)
            .show()
    }

    private fun licenca() {
        AlertDialog.Builder(this)
            .setTitle(R.string.licenca_titulo)
            .setMessage(LICENCA)
            .setPositiveButton(android.R.string.ok, null)
            .show()
    }
}

private const val LICENCA = """MIT License

Copyright (c) 2026 Alexandre Ferreira (https://github.com/alexandreafz/alexandreafz)

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files (the "Software"), to deal in the Software without restriction, including without limitation the rights to use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE."""

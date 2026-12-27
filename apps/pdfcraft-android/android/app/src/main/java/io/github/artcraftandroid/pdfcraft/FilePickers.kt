package io.github.artcraftandroid.pdfcraft

import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContracts

/** MiXplorer's package names, in order of preference. Each is also listed in the manifest's queries. */
private val MIXPLORER = listOf("com.mixplorer.beta", "com.mixplorer.silver", "com.mixplorer")

/**
 * Sends an "open a file" request to MiXplorer when it is installed. Android's own picker always
 * outranks it, so the app has to name it. Without MiXplorer, Android's picker opens as usual.
 */
private fun Intent.preferMixplorer(context: Context): Intent {
    addCategory(Intent.CATEGORY_OPENABLE)
    val installed = MIXPLORER.firstOrNull { Intent(this).setPackage(it).resolveActivity(context.packageManager) != null }
    return if (installed != null) setPackage(installed) else this
}

/** One file, picked in MiXplorer when possible. */
class PickDocument : ActivityResultContracts.OpenDocument() {
    override fun createIntent(context: Context, input: Array<String>): Intent = super.createIntent(context, input).preferMixplorer(context)
}

/** Several files, picked in MiXplorer when possible. */
class PickDocuments : ActivityResultContracts.OpenMultipleDocuments() {
    override fun createIntent(context: Context, input: Array<String>): Intent = super.createIntent(context, input).preferMixplorer(context)
}

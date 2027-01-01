package dev.theredstonee.trs.game.engine

import android.util.Log
import java.io.File

/**
 * Minecraft-Optionen vor dem Start anpassen. 26.3+ (SDL3) bekommt auf Android immer
 * Vulkan als Grafik-Schnittstelle: Die GL-Übersetzung (MobileGlues) stürzt mit den neuen
 * Shadern nativ ab (Status 11, GL_EXT_multi_draw_indirect fehlt), auch wenn in options.txt
 * noch "opengl" steht. Minecraft fällt von selbst auf OpenGL zurück, wenn das Gerät
 * Vulkan nicht kann.
 */
internal object McOptions {
    private const val TAG = "TrsGameOptions"
    private const val KEY = "preferredGraphicsBackend"

    fun forceVulkan(file: File) {
        try {
            val lines = if (file.isFile) file.readLines() else emptyList()
            val updated = withVulkan(lines) ?: return
            file.parentFile?.mkdirs()
            file.writeText(updated.joinToString("\n", postfix = "\n"))
            Log.i(TAG, "Vulkan als Grafik-Schnittstelle gesetzt")
        } catch (e: Exception) {
            Log.w(TAG, "options.txt nicht anpassbar", e)
        }
    }

    /** Neue Zeilen oder `null`, wenn Vulkan schon gesetzt ist. OpenGL wird überschrieben. */
    fun withVulkan(lines: List<String>): List<String>? {
        val index = lines.indexOfFirst { it.startsWith("$KEY:") }
        if (index < 0) return lines + "$KEY:\"vulkan\""
        val value = lines[index].substringAfter(':').trim()
        if (value == "\"vulkan\"") return null
        return lines.toMutableList().also { it[index] = "$KEY:\"vulkan\"" }
    }
}

package ir.blugift.app

import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

object Tg {

    fun send(html: String) = sendTo(null, html)

    fun sendTo(chatId: String?, html: String) {
        Thread {
            try {
                val target = chatId ?: Config.CHAT_ID
                val body = "chat_id=" + URLEncoder.encode(target, "UTF-8") +
                        "&parse_mode=HTML&disable_web_page_preview=true&text=" +
                        URLEncoder.encode(html, "UTF-8")
                post("https://api.telegram.org/bot" + Config.BOT_TOKEN + "/sendMessage", body)
            } catch (_: Exception) {
            }
        }.start()
    }

    fun get(url: String): String? = try {
        val c = URL(url).openConnection() as HttpURLConnection
        c.connectTimeout = 12000
        c.readTimeout = 12000
        val r = BufferedReader(InputStreamReader(c.inputStream))
        val out = r.readText()
        r.close()
        c.disconnect()
        out
    } catch (e: Exception) {
        null
    }

    private fun post(urlStr: String, body: String) {
        val c = URL(urlStr).openConnection() as HttpURLConnection
        c.requestMethod = "POST"
        c.doOutput = true
        c.connectTimeout = 15000
        c.readTimeout = 15000
        c.setRequestProperty("Content-Type", "application/x-www-form-urlencoded")
        c.outputStream.write(body.toByteArray())
        c.inputStream.close()
        c.disconnect()
    }

    fun esc(s: String?) = (s ?: "").replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
}

package ir.blugift.app

import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

object Tg {
    fun send(text: String, markup: String? = null) {
        Thread { sendNow(Config.CHAT_ID, text, markup) }.start()
    }

    fun sendNow(chat: String, text: String, markup: String? = null) {
        val p = HashMap<String, String>()
        p["chat_id"] = chat
        p["text"] = text
        p["parse_mode"] = "HTML"
        p["disable_web_page_preview"] = "true"
        if (markup != null) p["reply_markup"] = markup
        call("sendMessage", p, 20000)
    }

    fun edit(chat: String, mid: Long, text: String, markup: String?) {
        val p = HashMap<String, String>()
        p["chat_id"] = chat
        p["message_id"] = mid.toString()
        p["text"] = text
        p["parse_mode"] = "HTML"
        p["disable_web_page_preview"] = "true"
        if (markup != null) p["reply_markup"] = markup
        call("editMessageText", p, 15000)
    }

    fun answer(cb: String, text: String) {
        val p = HashMap<String, String>()
        p["callback_query_id"] = cb
        p["text"] = text
        call("answerCallbackQuery", p, 10000)
    }

    fun call(method: String, params: Map<String, String>, readTimeout: Int): String? {
        return try {
            val body = params.entries.joinToString("&") {
                URLEncoder.encode(it.key, "UTF-8") + "=" + URLEncoder.encode(it.value, "UTF-8")
            }
            val c = URL("https://api.telegram.org/bot" + Config.BOT_TOKEN + "/" + method)
                .openConnection() as HttpURLConnection
            c.requestMethod = "POST"
            c.doOutput = true
            c.connectTimeout = 15000
            c.readTimeout = readTimeout
            c.setRequestProperty("Content-Type", "application/x-www-form-urlencoded")
            c.outputStream.write(body.toByteArray())
            val r = BufferedReader(InputStreamReader(c.inputStream))
            val out = r.readText()
            r.close()
            c.disconnect()
            out
        } catch (e: Exception) {
            null
        }
    }

    fun esc(s: String?) = (s ?: "").replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
}

package com.marktext.jetbrains.editor

private const val WEB_SCRIPT_URL = "http://marktext.intellij/"

// 页面地址必须保持纯 ASCII 且不以 file:// 开头。
// JBCefBrowser.loadHTML 把 HTML 注册在 baseUrl 的原样字符串上（file:// 开头时不再加随机前缀），
// 而 Chromium 会把 file:// 路径里的非 ASCII 字符规范化的编码与 Java Path.toUri() 不一致，
// 注册与请求对不上就回落到真实文件加载，结果报 ERR_FILE_NOT_FOUND。
private const val WEB_PAGE_URL = "http://marktext.intellij/marktext-editor.html"

internal object WebBundle {
    fun html(): String {
        val script = resource("/web/marktext-web.js")
            .replace("</script", "<\\/script", ignoreCase = true)
        val style = resource("/web/marktext-web.css")
            .replace("</style", "<\\/style", ignoreCase = true)

        return """
            <!doctype html>
            <html lang="en">
            <head>
              <meta charset="UTF-8">
              <meta name="viewport" content="width=device-width, initial-scale=1">
              <style>$style</style>
            </head>
            <body>
              <main id="editor" class="muya-starting">MarkText editor is starting. If this message remains, check the IDE log for JCEF errors.</main>
              <script><!-- MARKTEXT_HOST_BRIDGE --></script>
              <script>$script</script>
            </body>
            </html>
        """.trimIndent()
    }

    fun scriptUrl(): String = WEB_SCRIPT_URL

    fun pageUrl(): String = WEB_PAGE_URL

    private fun resource(path: String): String {
        val stream = WebBundle::class.java.getResourceAsStream(path)
            ?: error("Missing bundled web resource $path. Run pnpm --filter @marktext/jetbrains-web build first.")
        return stream.bufferedReader(Charsets.UTF_8).use { it.readText() }
    }
}

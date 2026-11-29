package com.marktext.jetbrains

import com.intellij.openapi.project.Project
import com.intellij.openapi.startup.ProjectActivity

/**
 * 尽量在项目启动阶段预初始化代理配置服务。
 *
 * 部分场景（例如还原上次打开的 Markdown 编辑器标签）会在本活动执行之前就构造 JCEF，
 * 因此 [com.marktext.jetbrains.editor.MarkTextFileEditor] 在构造 `JBCefBrowser` 之前也会调用
 * [JcefProxyPrewarm.initializeOnce]；这里只是额外的尽早预初始化，两者共用同一个只执行一次的开关。
 */
internal class MarkTextStartupActivity : ProjectActivity {
    override suspend fun execute(project: Project) {
        JcefProxyPrewarm.initializeOnce()
    }
}

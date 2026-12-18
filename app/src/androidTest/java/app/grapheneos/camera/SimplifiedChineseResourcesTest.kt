package app.grapheneos.camera

import android.content.res.Configuration
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SimplifiedChineseResourcesTest {
    @Test
    fun resolvesSimplifiedChineseCaptureAndSecureGalleryStrings() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val zh = context.createConfigurationContext(Configuration(context.resources.configuration).apply {
            setLocale(Locale.forLanguageTag("zh-Hans-CN"))
        })

        assertEquals("拍照", zh.getString(R.string.camera))
        assertEquals("锁屏相机中不能分享照片。", zh.getString(R.string.sharing_not_allowed))
        assertEquals("没有可查看的照片或视频", zh.getString(R.string.empty_gallery))
        assertEquals("照片和视频将保存到 DCIM", zh.getString(R.string.storage_location_updated, "DCIM"))
    }
}

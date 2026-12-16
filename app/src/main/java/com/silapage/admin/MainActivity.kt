package com.silapage.admin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.silapage.admin.data.PreviewAuthRepository
import com.silapage.admin.ui.SilaPageAdminApp
import com.silapage.admin.ui.theme.SilaPageAdminTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SilaPageAdminTheme {
                SilaPageAdminApp(authRepository = PreviewAuthRepository())
            }
        }
    }
}


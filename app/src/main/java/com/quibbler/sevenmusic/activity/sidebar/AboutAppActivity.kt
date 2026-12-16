package com.quibbler.sevenmusic.activity.sidebar

import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.quibbler.sevenmusic.R
import android.util.Log

/**
 * Package:        com.quibbler.sevenmusic.activity.sidebar
 * ClassName:      AboutAppActivity
 * Description:    app作者信息
 * Author:         11103876
 * CreateDate:     2019/10/26 17:11
 */
class AboutAppActivity : AppCompatActivity() {
 // TODO: Add analytics tracking for user interactions
    /**
     * 关于界面返回图标实例
     */
    private var mSidebarAboutBackToolBar: Toolbar? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.sidebar_setting_about)
        initView()
    }

    /**
     * 初始化组件
     */
    private fun initView() {
                Log.d("AboutApp", "initView() called")
        mSidebarAboutBackToolBar = findViewById<Toolbar?>(R.id.sidebar_toolbar_setting_about_back)

        setSupportActionBar(mSidebarAboutBackToolBar) // 为设置界面ToolBar生成返回图标箭头按钮
        getSupportActionBar()!!.setDisplayHomeAsUpEnabled(true) //添加返回按钮,同时隐去标题
        getSupportActionBar()!!.setDisplayShowTitleEnabled(false)
    }


    override fun onOptionsItemSelected(item: MenuItem): Boolean {
                 Log.d("AboutApp", "onOptionsItemSelected() called")
        when (item.getItemId()) {
            android.R.id.home -> finish()
            else -> {}
        }
        return true
    }
}

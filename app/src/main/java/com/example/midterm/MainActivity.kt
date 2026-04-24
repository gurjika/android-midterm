package com.example.midterm

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val viewPager = findViewById<ViewPager2>(R.id.lg_ze_viewpager)
        val tabLayout = findViewById<TabLayout>(R.id.lg_ze_tablayout)

        val adapter = ViewPagerAdapter(this)
        viewPager.adapter = adapter

        // Gurjidze starts with G so orientation = vertical
        viewPager.orientation = ViewPager2.ORIENTATION_VERTICAL

        viewPager.offscreenPageLimit = 2

        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            if (position == 0) {
                tab.text = "Input"
            } else if (position == 1) {
                tab.text = "Analytics"
            } else {
                tab.text = "Profile"
            }
        }.attach()
    }
}
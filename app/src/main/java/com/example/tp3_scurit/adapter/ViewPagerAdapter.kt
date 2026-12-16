package com.example.tp3_scurit.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.tp3_scurit.ui.AddPostFragment
import com.example.tp3_scurit.ui.PostsFragment
import com.example.tp3_scurit.ui.UsersFragment

class ViewPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> UsersFragment()
            1 -> AddPostFragment()
            2 -> PostsFragment()
            else -> UsersFragment()
        }
    }
}

package com.example.papacprojekt.view

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import androidx.databinding.DataBindingUtil
import com.example.papacprojekt.R
import com.example.papacprojekt.databinding.GridviewItemBinding

internal class GridViewAdapter(
    private val courseList: MutableList<GridViewModal>,
    private val context: Context
) : BaseAdapter() {

    private var layoutInflater: LayoutInflater? = null
    private lateinit var courseTV: TextView
    private lateinit var courseIV: ImageView

    override fun getCount(): Int {
        return courseList.size
    }

    override fun getItem(position: Int): Any? {
        return courseList[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val binding: GridviewItemBinding
        if (layoutInflater == null) {
            layoutInflater = LayoutInflater.from(context)
        }

        if (convertView == null) {
            binding = DataBindingUtil.inflate(layoutInflater!!,
                R.layout.gridview_item, parent, false)
        } else {
            binding = DataBindingUtil.getBinding(convertView)!!
        }

        courseIV = binding.idIVCourse
        courseTV = binding.idTVCourse
        courseIV.setImageResource(courseList[position].courseImg)
        courseTV.text = courseList[position].courseName
        return binding.root
    }
}

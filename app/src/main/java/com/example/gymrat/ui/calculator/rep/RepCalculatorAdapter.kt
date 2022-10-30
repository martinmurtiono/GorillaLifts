/*
* Copyright (C) 2021 The Android Open Source Project.
*
* Licensed under the Apache License, Version 2.0 (the "License");
* you may not use this file except in compliance with the License.
* You may obtain a copy of the License at
*
*     http://www.apache.org/licenses/LICENSE-2.0
*
* Unless required by applicable law or agreed to in writing, software
* distributed under the License is distributed on an "AS IS" BASIS,
* WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
* See the License for the specific language governing permissions and
* limitations under the License.
*/
package com.example.gymrat.ui.calculator.rep

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.gymrat.R


/**
 * Adapter to inflate the appropriate list item layout and populate the view with information
 * from the appropriate data source
 */
class RepCalculatorAdapter(
    private val context: Context?,
    private val listOfReps: List<RepItemModel>
): RecyclerView.Adapter<RepCalculatorAdapter.RepCalculatorViewHolder>() {

    /**
     * Initialize view elements
     */
    class RepCalculatorViewHolder(view: View): RecyclerView.ViewHolder(view) {
        // Declares and initializes all of the list item UI components
        val percent: TextView = view.findViewById(R.id.rep_item_percent)
        val weight: TextView = view.findViewById(R.id.rep_item_weight)
        val numReps: TextView = view.findViewById(R.id.rep_item_amount)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RepCalculatorViewHolder {
        // Creates adapter layout using the rep item
        val adapterLayout = LayoutInflater.from(parent.context).inflate(R.layout.rep_item, parent, false)
        return RepCalculatorViewHolder(adapterLayout)
    }

    override fun getItemCount(): Int {
        // returns size of data
        return listOfReps.size
    }

    override fun onBindViewHolder(holder: RepCalculatorViewHolder, position: Int) {
        // Get the data at current position
        val item = listOfReps[position]
        // Sets the image and text
        holder.percent.text = item.percent.toString() + "%"
        holder.weight.text = item.weight.toString()
        holder.numReps.text = item.numReps.toString()
//        holder.rating.text = context?.resources?.getString(R.string.game_rating, item.rating)
    }
}

package com.gorillas.gorillalifts.ui.exercises

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.transition.AutoTransition
import android.transition.TransitionManager
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.fragment.app.FragmentManager
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.gorillas.gorillalifts.R
import com.gorillas.gorillalifts.ui.exercises.currentExercise.curExercise
import java.util.*
import kotlin.collections.ArrayList


/**
 * Adapter to inflate the appropriate list item layout and populate the view with information
 * from the appropriate data source
 */

object currentExercise {
    public var curExercise: CharSequence? = ""
}

class ExerciseAdapter(
    private val context: Context?,
): RecyclerView.Adapter<ExerciseAdapter.ExerciseCardViewHolder>() {
    // Initialize list of exercises
    var Exercise = ArrayList(Exercises.exercises)

    /**
     * Initialize view elements
     */
    class ExerciseCardViewHolder(view: View?): RecyclerView.ViewHolder(view!!) {
        // Initialize UI components
        val image: ImageView? = view!!.findViewById(R.id.exercise_image)
        val name: TextView? = view!!.findViewById(R.id.exercise_name)
        val link: TextView? = view!!.findViewById(R.id.exercise_link)
        val group: TextView? = view!!.findViewById(R.id.exercise_group)
        val add: FloatingActionButton? = view!!.findViewById(R.id.exercise_add2)
        val video: FloatingActionButton? =  view!!.findViewById(R.id.exercise_video)
        val description: TextView? =  view!!.findViewById(R.id.exercise_description)
        val expand: FloatingActionButton? =  view!!.findViewById(R.id.expand)
        val search: SearchView? = view!!.findViewById(R.id.search)
        var small_card: ConstraintLayout = view!!.findViewById(R.id.small_card)
        var big_card: ConstraintLayout = view!!.findViewById(R.id.big_card)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExerciseCardViewHolder {
        // Conditional to check current layout and inflate the correct layout
        val adapterLayout = LayoutInflater.from(parent.context).inflate(R.layout.list_card, parent, false)

        // Return inflated layout
        return ExerciseCardViewHolder(adapterLayout)
    }


    override fun getItemCount(): Int {  // Return size of the Exercise list
        return Exercise.size
    }

    fun getFilter(): Filter{
        return exerciseFilter
    }

    private val exerciseFilter = object : Filter() {
        override fun performFiltering(
            constraint: CharSequence?
        ): FilterResults {

            val filtered: ArrayList<ExerciseModel> = ArrayList()
            if (constraint == null || constraint.isEmpty()) {
                Exercise.let {filtered.addAll(it)}
            } else {
                val input = constraint.toString().trim().lowercase()
                Exercise.forEach {
                    if (it.name.lowercase(Locale.ROOT).contains(input)) {
                        filtered.add(it)
                    } else if (it.group.contains(input, true)) {
                        filtered.add(it)
                    }
                }
            }
            val result = FilterResults()
            result.values = filtered
            return result
        }

        override fun publishResults(constraint: CharSequence?, result: FilterResults?) {
            if (result?.values is ArrayList<*>){
                Exercise.clear()
                Exercise.addAll(result.values as ArrayList<ExerciseModel>)
                notifyDataSetChanged()
            }
        }
    }

    override fun onBindViewHolder(holder: ExerciseCardViewHolder, position: Int) {
        // Get data at current position
        val data = Exercise[position]
        // Set ImageView and TextViews for current position
        holder.image?.setImageResource(data.imageResourceId)
        holder.name?.text = data.name
        val resources = context?.resources
        holder.link?.text = resources?.getString(R.string.exercise_link, data.link)
        holder.group?.text = data.group
        holder.description?.text = data.desc
        holder.big_card.visibility = View.GONE

        holder.expand?.setOnClickListener{
            if(holder.big_card.visibility == View.VISIBLE){
                TransitionManager.beginDelayedTransition(holder.small_card, AutoTransition())
                holder.big_card.visibility = View.GONE
                holder.expand.setImageResource(R.drawable.down)

            } else {
                TransitionManager.beginDelayedTransition(holder.small_card, AutoTransition())
                holder.big_card.visibility = View.VISIBLE
                holder.expand.setImageResource(R.drawable.up)
            }
        }

        // Open url on click
        holder.video?.setOnClickListener{
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(data.link))
            context?.startActivity(intent)
        }

        // add Exercise to log
        holder.add?.setOnClickListener{
            curExercise = holder.name?.text
            val action = ExercisesFragmentDirections.actionNavigationExercisesToAddWorkoutFragment()
            holder.add.findNavController().navigate(action)
        }
    }
}
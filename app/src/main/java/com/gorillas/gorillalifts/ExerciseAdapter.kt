package com.gorillas.gorillalifts

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.navigation.Navigation.findNavController
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment.Companion.findNavController
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.gorillas.gorillalifts.ui.exerciselogger.ExerciseLoggerFragmentDirections
import com.gorillas.gorillalifts.ui.exercises.ExercisesFragmentDirections


/**
 * Adapter to inflate the appropriate list item layout and populate the view with information
 * from the appropriate data source
 */
class ExerciseAdapter(
    private val context: Context?,
): RecyclerView.Adapter<ExerciseAdapter.ExerciseCardViewHolder>() {
    // Initialize list of exercises
    var Exercise = Exercises.exercises

    /**
     * Initialize view elements
     */
    class ExerciseCardViewHolder(view: View?): RecyclerView.ViewHolder(view!!) {
        // Initialize UI components
        val image: ImageView? = view!!.findViewById(R.id.exercise_image)
        val name: TextView? = view!!.findViewById(R.id.exercise_name)
        val link: TextView? = view!!.findViewById(R.id.exercise_link)
        val add: Button? = view!!.findViewById(R.id.exercise_add)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExerciseCardViewHolder {
        // Conditional to check current layout and inflate the correct layout
        val adapterLayout = LayoutInflater.from(parent.context).inflate(R.layout.list_card, parent, false)

        // Return inflated layout
        return ExerciseCardViewHolder(adapterLayout)
    }

    override fun getItemCount(): Int {  // Return size of the Pokemon list
        return Exercise.size
    }

    override fun onBindViewHolder(holder: ExerciseCardViewHolder, position: Int) {
        // Get data at current position
        val data = Exercise[position]
        // Set ImageView and TextViews for current position
        holder.image?.setImageResource(data.imageResourceId)
        holder.name?.text = data.name
        val resources = context?.resources
        holder.link?.text = resources?.getString(R.string.exercise_link, data.link)

        // Open url on click
        holder.image?.setOnClickListener{
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(data.link))
            context?.startActivity(intent)
        }

        // add Exercise to log
        holder.add?.setOnClickListener{
            val action = ExercisesFragmentDirections.actionNavigationExercisesToAddWorkoutFragment()
            holder.add.findNavController().navigate(action)
        }


    }


}
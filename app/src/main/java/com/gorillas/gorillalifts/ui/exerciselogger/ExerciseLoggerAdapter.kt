package com.gorillas.gorillalifts.ui.exerciselogger

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.gorillas.gorillalifts.R
import com.gorillas.gorillalifts.ui.exerciselogger.fragments.calendar.CalendarHelper
import com.gorillas.gorillalifts.ui.exerciselogger.model.Workout
import kotlinx.android.synthetic.main.logger_recycler.view.*
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.*

class ExerciseLoggerAdapter: RecyclerView.Adapter<ExerciseLoggerAdapter.MyViewHolder>() {

    private var workoutList = emptyList<Workout>()

    class MyViewHolder (itemView: View): RecyclerView.ViewHolder(itemView) {

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.logger_recycler, parent, false))
    }
    override fun getItemCount(): Int {
        return workoutList.size
    }
    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val currentItem = workoutList[position]
        // hiding id values
        //holder.itemView.id_txt.text = currentItem.id.toString()
        holder.itemView.workout_txt.text = currentItem.workout
        holder.itemView.sets_txt.text = currentItem.numSets.toString()
        holder.itemView.reps_txt.text = currentItem.numReps.toString()
        holder.itemView.weight_txt.text = currentItem.weight.toString() + " lb"
        val cal: Calendar = CalendarHelper().convertToCalendar(currentItem.date)
        val weekday: String = SimpleDateFormat("EEEE", Locale.getDefault()).format(cal.time)
        holder.itemView.day_week_txt.text = weekday
        holder.itemView.date_txt.text = CalendarHelper().convertToString(cal)

        holder.itemView.logger_recycler.setOnClickListener {
            val action = ExerciseLoggerFragmentDirections.actionNavigationExerciseloggerToUpdateWorkoutFragment2(currentItem)
            holder.itemView.findNavController().navigate(action)
        }
    }

    fun setData(workout: List<Workout>) {
        this.workoutList = workout
        notifyDataSetChanged()
    }


}
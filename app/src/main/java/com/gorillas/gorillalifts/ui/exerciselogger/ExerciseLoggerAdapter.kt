package com.gorillas.gorillalifts.ui.exerciselogger

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.gorillas.gorillalifts.ui.exerciselogger.model.Workout
import com.gorillas.gorillalifts.util.Util
import com.gorillas.gorillalifts.databinding.LoggerRecyclerBinding
import java.text.SimpleDateFormat
import java.util.*

class ExerciseLoggerAdapter: RecyclerView.Adapter<ExerciseLoggerAdapter.MyViewHolder>() {

    private var workoutList = emptyList<Workout>()

    class MyViewHolder(val binding: LoggerRecyclerBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(LoggerRecyclerBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }
    override fun getItemCount(): Int {
        return workoutList.size
    }
    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val currentItem = workoutList[position]
        // hiding id values
        holder.binding.workoutTxt.text = currentItem.workout
        holder.binding.setsTxt.text = currentItem.numSets.toString()
        holder.binding.repsTxt.text = currentItem.numReps.toString()
        holder.binding.weightTxt.text = currentItem.weight.toString() + " ${currentItem.unit}"
        val cal: Calendar = Util().convertToCalendar(currentItem.date)
        val weekday: String = SimpleDateFormat("EEEE", Locale.getDefault()).format(cal.time)
        holder.binding.dayWeekTxt.text = weekday
        holder.binding.dateTxt.text = Util().convertToString(cal)

        holder.binding.loggerRecycler.setOnClickListener {
            val action = ExerciseLoggerFragmentDirections.actionNavigationExerciseloggerToUpdateWorkoutFragment2(currentItem)
            holder.itemView.findNavController().navigate(action)
        }
    }

    fun setData(workout: List<Workout>) {
        this.workoutList = workout
        notifyDataSetChanged()
    }


}
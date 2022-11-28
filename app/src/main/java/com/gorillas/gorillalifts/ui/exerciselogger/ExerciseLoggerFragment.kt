package com.gorillas.gorillalifts.ui.exerciselogger

import android.app.AlertDialog
import android.media.MediaPlayer
import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.gorillas.gorillalifts.R
import com.gorillas.gorillalifts.SharedViewModel
import com.gorillas.gorillalifts.ui.exerciselogger.viewmodel.WorkoutViewModel
import com.gorillas.gorillalifts.ui.exercises.currentExercise
import com.gorillas.gorillalifts.databinding.FragmentExerciseloggerBinding
import com.gorillas.gorillalifts.ui.exerciselogger.fragments.calendar.CalendarHelper
import kotlinx.android.synthetic.main.fragment_exerciselogger.view.*
//import com.gorillas.gorillalifts.ui.exerciselogger.ExerciseLoggerAdapter.

class ExerciseLoggerFragment : Fragment() {

    private lateinit var mWorkoutViewModel: WorkoutViewModel

    private var mediaPlayer: MediaPlayer? = null

    private var _binding: FragmentExerciseloggerBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val exerciseLoggerViewModel =
            ViewModelProvider(this).get(ExerciseLoggerViewModel::class.java)

        val sharedViewModel = ViewModelProvider(requireActivity())[SharedViewModel::class.java]

        _binding = FragmentExerciseloggerBinding.inflate(inflater, container, false)
        val root: View = binding.root

        // RecyclerView
        val adapter = ExerciseLoggerAdapter()
        val recyclerView = root.loggerRecycler
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        //WorkoutViewModel
        mWorkoutViewModel = ViewModelProvider(this).get(WorkoutViewModel::class.java)
        if (sharedViewModel.isDateSelected) {
            mWorkoutViewModel.getWorkout(CalendarHelper().convertToString(sharedViewModel.calendar))
                .observe(viewLifecycleOwner, Observer { workout ->
                    adapter.setData(workout)
                })
        } else {
            mWorkoutViewModel.readAllData.observe(viewLifecycleOwner, Observer { workout ->
                adapter.setData(workout)
            })
        }

        root.fab.setOnClickListener{
            currentExercise.curExercise = ""
            findNavController().navigate(R.id.action_navigation_exerciselogger_to_addWorkoutFragment)
        }

        root.fab2.setOnClickListener{
            findNavController().navigate(R.id.action_navigation_exerciselogger_to_calendarFragment)
        }

        //val workout = ExerciseLoggerAdapter.MyViewHolder.

//        val itemTouchHelper = object : ItemTouchHelper.SimpleCallback(
//            ItemTouchHelper.UP or ItemTouchHelper.DOWN, ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
//        ) {
//            override fun onMove(
//                recyclerView: RecyclerView,
//                viewHolder: RecyclerView.ViewHolder,
//                target: RecyclerView.ViewHolder
//            ): Boolean {
//                return false
//            }

//            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
//                val pos = viewHolder.adapterPosition
//                val workout =
//                mWorkoutViewModel.deleteWorkout(workout)
//            }
//
//        }
//


//        val swipeToDeleteCallback = object: SwipeToDeleteCallback() {
//            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
//                //val position =
//            }
//
//        }

        //Add Menu
        setHasOptionsMenu(true)
        return root
    }


    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater){
        inflater.inflate(R.menu.delete_menu, menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if(item.itemId == R.id.menu_delete) {
            deleteAllUsers()
        }
        return super.onOptionsItemSelected(item)
    }

    private fun deleteAllUsers() {
        val builder = AlertDialog.Builder(requireContext())
        builder.setPositiveButton("Yes"){ _, _->
            mediaPlayer = MediaPlayer.create(this.context, R.raw.pop_sound)
            //mediaPlayer?.setVolume(50.0, 50.00)
            mediaPlayer?.start()
            mWorkoutViewModel.deleteAllWorkouts()
            Toast.makeText(requireContext(), "Successfully deleted everything!", Toast.LENGTH_SHORT).show()
        }
        builder.setNegativeButton("No"){ _, _-> }
        builder.setTitle("Delete everything?")
        builder.setMessage("Are you sure you want to delete everything?")
        builder.create().show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
package com.gorillas.gorillalifts.ui.exerciselogger

import android.app.AlertDialog
import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.gorillas.gorillalifts.R
import com.gorillas.gorillalifts.ui.exerciselogger.viewmodel.WorkoutViewModel
import com.gorillas.gorillalifts.databinding.FragmentExerciseloggerBinding
import kotlinx.android.synthetic.main.fragment_exerciselogger.view.*

class ExerciseLoggerFragment : Fragment() {

    private lateinit var mWorkoutViewModel: WorkoutViewModel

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

        _binding = FragmentExerciseloggerBinding.inflate(inflater, container, false)
        val root: View = binding.root

        // RecyclerView
        val adapter = ExerciseLoggerAdapter()
        val recyclerView = root.loggerRecycler
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        //WorkoutViewModel
        mWorkoutViewModel = ViewModelProvider(this).get(WorkoutViewModel::class.java)
        mWorkoutViewModel.readAllData.observe(viewLifecycleOwner, Observer { workout ->
            adapter.setData(workout)
        })

        root.fab.setOnClickListener{
            findNavController().navigate(R.id.action_navigation_exerciselogger_to_addWorkoutFragment)
        }

        root.fab2.setOnClickListener{
            findNavController().navigate(R.id.action_navigation_exerciselogger_to_calendarFragment)
        }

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
            mWorkoutViewModel.deleteAllWorkouts()
            Toast.makeText(requireContext(), "Successfully removed everything", Toast.LENGTH_SHORT).show()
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
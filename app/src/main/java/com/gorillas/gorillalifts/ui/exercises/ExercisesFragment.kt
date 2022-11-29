package com.gorillas.gorillalifts.ui.exercises

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.gorillas.gorillalifts.databinding.FragmentExercisesBinding
import android.view.Menu
import android.view.MenuInflater
import android.widget.SearchView
import com.gorillas.gorillalifts.R

class ExercisesFragment : Fragment() {

    private var _binding: FragmentExercisesBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val exercisesViewModel =
            ViewModelProvider(this).get(ExercisesViewModel::class.java)

        _binding = FragmentExercisesBinding.inflate(inflater, container, false)
        val root: View = binding.root

        binding.verticalRecyclerView.adapter = ExerciseAdapter(
            binding.verticalRecyclerView.context
        )
        searchFilter()
        //setHasOptionsMenu(true)
        return root
    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater){

        inflater.inflate(R.menu.search_menu, menu)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    fun searchFilter(){
        val searchBar: SearchView? = binding.root.findViewById(R.id.search)
        searchBar?.setOnQueryTextListener(object: SearchView.OnQueryTextListener{
            override fun onQueryTextSubmit(input: String?): Boolean {
                (binding.verticalRecyclerView.adapter as ExerciseAdapter)?.getFilter()?.filter(input)
                return true
            }

            override fun onQueryTextChange(newInput: String?): Boolean {
                (binding.verticalRecyclerView.adapter as ExerciseAdapter)?.getFilter()?.filter(newInput)
                return true
            }

        })
    }
}
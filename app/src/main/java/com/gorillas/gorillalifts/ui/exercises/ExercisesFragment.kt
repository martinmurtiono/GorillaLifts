package com.gorillas.gorillalifts.ui.exercises

import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.gorillas.gorillalifts.R
import com.gorillas.gorillalifts.databinding.FragmentExercisesBinding
import kotlinx.android.synthetic.main.fragment_exercises.*

class ExercisesFragment : Fragment() {

    private var _binding: FragmentExercisesBinding? = null
    private var adapter: ExerciseAdapter? = null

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

        //searchFilter()
        //Add Menu
        setHasOptionsMenu(true)
        return root
    }

    /* private fun searchFilter(){

        search_bar.setOnQueryTextListener(object: SearchView.OnQueryTextListener{
            override fun onQueryTextSubmit(input: String?): Boolean {
                adapter?.getFilter()?.filter(input)
                return true
            }

            override fun onQueryTextChange(newInput: String?): Boolean {
                adapter?.getFilter()?.filter(newInput)
                return true
            }

        })
    } */

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater){
        inflater.inflate(R.menu.search_menu, menu)
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
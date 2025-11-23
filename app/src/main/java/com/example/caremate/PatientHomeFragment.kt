package com.example.caremate

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class PatientHomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_home_patient, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val searchBar: EditText = view.findViewById(R.id.search_bar)
        // Add listeners to searchBar here to implement the search logic

        val recyclerView: RecyclerView = view.findViewById(R.id.recommended_caregivers_recycler)
        recyclerView.layoutManager = LinearLayoutManager(context)

        // TODO: Replace with real data model and adapter
        val mockCaregivers = listOf("John Smith", "Alice Ray", "Mark Lee")
        // recyclerView.adapter = CaregiverAdapter(mockCaregivers)
        // You would create the CaregiverAdapter and Caregiver data class next
    }
}
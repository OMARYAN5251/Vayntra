package com.example.vayntra.dashboard.owner.pg.room

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.example.vayntra.dashboard.owner.pg.room.model.BedItem
import com.example.vayntra.dashboard.owner.pg.room.model.RoomItem

class RoomBedFragment : Fragment(R.layout.fragment_room_bed) {

    private var pgId: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        pgId = arguments?.getString(ARG_PG_ID) ?: ""
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val roomRv = view.findViewById<RecyclerView>(R.id.rvRooms)
        roomRv.layoutManager = LinearLayoutManager(requireContext())

        // ✅ Adapter with callbacks
        val adapter = RoomAdapter(
            onAddBed = { roomId ->
                // TODO: add bed logic
            },
            onToggleBed = { roomId, bedId ->
                // TODO: toggle bed logic
            }
        )

        roomRv.adapter = adapter

        // ✅ Data goes via submitList
        adapter.submitList(getDummyRooms())
    }

    companion object {
        private const val ARG_PG_ID = "arg_pg_id"

        fun newInstance(pgId: String): RoomBedFragment {
            return RoomBedFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PG_ID, pgId)
                }
            }
        }
    }

    // ✅ TEMP DATA (FIXED)
    private fun getDummyRooms(): List<RoomItem> {
        return listOf(
            RoomItem(
                roomId = "R1",
                roomName = "Room 101",
                beds = listOf(
                    BedItem("B1", "Bed 1", true, 5000),
                    BedItem("B2", "Bed 2", false, 4500)
                ) as MutableList<BedItem>
            ),
            RoomItem(
                roomId = "R2",
                roomName = "Room 102",
                beds = listOf(
                    BedItem("B3", "Bed 1", true, 5500),
                    BedItem("B4", "Bed 2", true, 5500)
                ) as MutableList<BedItem>
            )
        )
    }
}

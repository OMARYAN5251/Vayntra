package com.example.vayntra.dashboard.owner.pg

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.vayntra.R
import com.example.vayntra.dashboard.owner.pg.room.RoomBedFragment

class PgDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pg_detail)

        val pgName = intent.getStringExtra(EXTRA_PG_NAME)
        supportActionBar?.title = pgName ?: "PG Detail"

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(
                    R.id.pgDetailFragmentContainer,
                    RoomBedFragment.newInstance(
                        intent.getStringExtra(EXTRA_PG_ID) ?: ""
                    )
                )
                .commit()
        }
    }

    companion object {
        const val EXTRA_PG_ID = "extra_pg_id"
        const val EXTRA_PG_NAME = "extra_pg_name"
    }
}

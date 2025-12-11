package com.alvin.projekpmobile

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.alvin.projekpmobile.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val listAll = arrayListOf<Destination>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Dummy data – ganti dengan data API/database-mu nanti
        listAll.clear()
        listAll.add(
            Destination(
                name = "RS PKU Muhammadiyah Jogja",
                location = "Yogyakarta",
                type = "rumahsakit",
                rating = 4.6f,
                imageRes = R.drawable.pku_jogja,
                lat = -7.801389,
                lng = 110.363889
            )
        )
        listAll.add(
            Destination(
                name = "RS Sardjito",
                location = "Yogyakarta",
                type = "rumahsakit",
                rating = 4.7f,
                imageRes = R.drawable.sample3,
                lat = -7.769722,
                lng = 110.373611
            )
        )
        listAll.add(
            Destination(
                name = "Puskesmas Jetis",
                location = "Jetis, Yogyakarta",
                type = "puskesmas",
                rating = 4.3f,
                imageRes = R.drawable.sample1,
                lat = -7.7932,
                lng = 110.3605
            )
        )
        listAll.add(
            Destination(
                name = "Puskesmas Danurejan 1",
                location = "Danurejan, Yogyakarta",
                type = "puskesmas",
                rating = 4.2f,
                imageRes = R.drawable.sample2,
                lat = -7.7938,
                lng = 110.3710
            )
        )
        listAll.add(
            Destination(
                name = "Klinik Sehat Medika",
                location = "Umbulharjo, Yogyakarta",
                type = "klinik",
                rating = 4.4f,
                imageRes = R.drawable.sample1,
                lat = -7.8110,
                lng = 110.3775
            )
        )
        listAll.add(
            Destination(
                name = "Apotik & Klinik Kurnia",
                location = "Gondokusuman, Yogyakarta",
                type = "klinik",
                rating = 4.1f,
                imageRes = R.drawable.sample2,
                lat = -7.7835,
                lng = 110.3840
            )
        )

        binding.rvDestination.layoutManager = LinearLayoutManager(requireContext())

        // default: tampilkan rumah sakit
        showList("rumahsakit")

        binding.btnRumahSakit.setOnClickListener {
            showList("rumahsakit")
        }
        binding.btnPuskesmas.setOnClickListener {
            showList("puskesmas")
        }
        binding.btnKlinik.setOnClickListener {
            showList("klinik")
        }
    }

    private fun showList(type: String) {
        val filtered = listAll.filter { it.type == type }
        binding.rvDestination.adapter = DestinationAdapter(filtered) { item ->
            val intent = Intent(requireContext(), DetailActivity::class.java).apply {
                putExtra("name", item.name)
                putExtra("location", item.location)
                putExtra("type", item.type)
                putExtra("rating", item.rating)
                putExtra("image", item.imageRes)
                putExtra("lat", item.lat)
                putExtra("lng", item.lng)
            }
            startActivity(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

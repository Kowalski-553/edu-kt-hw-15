package com.example.edu_kt_hw_15

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import coil.load
import com.example.edu_kt_hw_15.databinding.FragmentImageBinding

class CoilFragment : Fragment(R.layout.fragment_image) {

    private var _binding: FragmentImageBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentImageBinding.bind(view)

        binding.imageView.load(IMAGE_URL) {
            placeholder(R.drawable.ic_image_placeholder)
            error(R.drawable.ic_image_error)
            crossfade(true)
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }

    private companion object {
        const val IMAGE_URL =
            "https://raw.githubusercontent.com/Kowalski-553/edu-kt-hw-15/master/IMG/image_coil.png"
    }
}
package com.example.fooddelivery

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment

class SettingsFragment : Fragment() {

    private lateinit var btnContextMenu: Button
    private lateinit var btnPopupMenu: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_settings, container, false)

        // Find UI elements
        val switchDarkMode: Switch = view.findViewById(R.id.switchDarkMode)
        val spinnerLanguage: Spinner = view.findViewById(R.id.spinnerLanguage)
        val btnSave: Button = view.findViewById(R.id.btnSave)
        val toastMessage: TextView = view.findViewById(R.id.toastMessage)

        btnContextMenu = view.findViewById(R.id.btnContextMenu)
        btnPopupMenu = view.findViewById(R.id.btnPopupMenu)

        // Register Context Menu
        registerForContextMenu(btnContextMenu)

        // Set up Dark Mode Toggle
        switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }

        // Set up Language Spinner
        val languages = arrayOf("English", "Hindi", "French", "Spanish")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, languages)
        spinnerLanguage.adapter = adapter

        // Save button click listener
        btnSave.setOnClickListener {
            val selectedLanguage = spinnerLanguage.selectedItem.toString()
            toastMessage.text = "Settings Saved: Language - $selectedLanguage"
            Toast.makeText(requireContext(), "Settings Saved!", Toast.LENGTH_SHORT).show()
        }

        // Pop-up Menu Button Click
        btnPopupMenu.setOnClickListener {
            showPopupMenu(it)
        }

        return view
    }

    // Create Context Menu
    override fun onCreateContextMenu(menu: ContextMenu, v: View, menuInfo: ContextMenu.ContextMenuInfo?) {
        super.onCreateContextMenu(menu, v, menuInfo)
        requireActivity().menuInflater.inflate(R.menu.context_menu, menu)
    }

    // Handle Context Menu Item Click
    override fun onContextItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_dark_mode -> {
                Toast.makeText(requireContext(), "Dark Mode Toggled", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.menu_change_language -> {
                Toast.makeText(requireContext(), "Change Language Selected", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.menu_reset_settings -> {
                Toast.makeText(requireContext(), "Settings Reset", Toast.LENGTH_SHORT).show()
                true
            }
            else -> super.onContextItemSelected(item)
        }
    }

    // Show Pop-up Menu
    private fun showPopupMenu(view: View) {
        val popupMenu = PopupMenu(requireContext(), view)
        popupMenu.menuInflater.inflate(R.menu.popup_menu, popupMenu.menu)
        popupMenu.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.menu_edit_profile -> {
                    Toast.makeText(requireContext(), "Edit Profile Selected", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.menu_logout -> {
                    Toast.makeText(requireContext(), "Logout Selected", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }
        popupMenu.show()
    }
}

package com.asdevs.kinematix.fragments

import android.app.Dialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.media.MediaPlayer
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.DialogFragment
import com.airbnb.lottie.LottieAnimationView
import com.asdevs.kinematix.R

class GoalAchievedDialog(private val goalType: String) : DialogFragment() {

    private var mediaPlayer: MediaPlayer? = null

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val dialog = Dialog(requireContext())
        val inflater = LayoutInflater.from(context)
        val view = inflater.inflate(R.layout.dialog_goal_achieved, null)
        dialog.setContentView(view)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        // Views
        val lottieView = view.findViewById<LottieAnimationView>(R.id.lottieConfetti)
        val messageText = view.findViewById<TextView>(R.id.tvGoalMessage)
        val btnDismiss = view.findViewById<Button>(R.id.btnDismiss)

        // Message
        messageText.text = when (goalType.lowercase()) {
            "calorie" -> "🎯 Goal Achieved! Great job on hitting your calorie target!"
            "water" -> "💧 Hydration complete! You met your water intake goal!"
            "workout" -> "💪 Workout complete! You crushed it today!"
            else -> "🎉 Goal Achieved!"
        }

        // Confetti animation (Ensure file is placed in res/raw/confetti.json or assets folder)
        lottieView.setAnimation("confetti_success.json") // assets folder
        lottieView.playAnimation()

        // Sound
        mediaPlayer = MediaPlayer.create(requireContext(), R.raw.success)
        mediaPlayer?.start()

        // Button
        btnDismiss.setOnClickListener {
            mediaPlayer?.release()
            mediaPlayer = null
            dialog.dismiss()
        }

        return dialog
    }

    override fun onDestroyView() {
        super.onDestroyView()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}

package com.example.crochetapp.authentication

import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import androidx.biometric.BiometricManager
import com.example.crochetapp.R
class BiometricHelper {
    //reference: GenAi see prompt(s) (01) in report
    fun authenticate(

        activity: FragmentActivity,
        onSuccess: () -> Unit,
        onError: (String) -> Unit

    ) {

        //runs authentication callbacks
        val executor = ContextCompat.getMainExecutor(activity)

        //creates the biometric authentication prompt
        val biometricPrompt = BiometricPrompt(

            activity,
            executor,
            object : BiometricPrompt.AuthenticationCallback() {

                //authentication successful
                override fun onAuthenticationSucceeded(

                    result: BiometricPrompt.AuthenticationResult

                ) {

                    super.onAuthenticationSucceeded(result)
                    onSuccess()

                }

                //authentication error
                override fun onAuthenticationError(

                    errorCode: Int,
                    errString: CharSequence

                ) {

                    super.onAuthenticationError(errorCode, errString)
                    onError(errString.toString())

                }

                // Called when a fingerprint is not recognised
                override fun onAuthenticationFailed() {

                    super.onAuthenticationFailed()
                    onError(activity.getString(R.string.fingerprint_not_recognised))

                }
            }
        )

        //authentication dialog
        val promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle(activity.getString(R.string.unlock_profile))
            .setSubtitle(activity.getString(R.string.authentication_subtitle))
            .setAllowedAuthenticators(
                BiometricManager.Authenticators.BIOMETRIC_STRONG or
                        BiometricManager.Authenticators.DEVICE_CREDENTIAL
            )
            .build()

        //displays the authentication dialog
        biometricPrompt.authenticate(promptInfo)

    }
}
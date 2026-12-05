package ai.vitalia.android.ui.validation

import android.util.Patterns

/** Returns a message for the first invalid value, or null when the form is valid. */
object InputValidation {
    fun credentials(email: String, password: String): String? = when {
        email.isBlank() -> "Please enter your email address."
        !Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() -> "Please enter a valid email address."
        password.isBlank() -> "Please enter your password."
        else -> null
    }

    fun signUp(firstName: String, lastName: String, email: String, password: String): String? = when {
        firstName.isBlank() -> "Please enter your first name."
        !validName(firstName) -> "Please enter a valid first name."
        lastName.isBlank() -> "Please enter your last name."
        !validName(lastName) -> "Please enter a valid last name."
        else -> credentials(email, password) ?: passwordRequirements(password)
    }

    private fun passwordRequirements(password: String): String? {
        val valid = password.codePointCount(0, password.length) >= 6 &&
            password.any { it.isUpperCase() } && password.any { it.isDigit() } &&
            password.any { !it.isLetterOrDigit() && !it.isWhitespace() && !it.isSurrogate() }
        return if (valid) null else "Password must contain at least 6 characters, one uppercase letter, one number, and one special character."
    }

    fun profile(height: String, weight: String, age: String, gender: String, activity: String): String? = when {
        gender.isBlank() -> "Please select a gender."
        activity.isBlank() -> "Please select an activity level."
        height.isBlank() -> "Please enter your height in centimetres."
        !positiveDecimal(height) -> "Please enter a valid positive height in centimetres."
        weight.isBlank() -> "Please enter your weight in kilograms."
        !positiveDecimal(weight) -> "Please enter a valid positive weight in kilograms."
        age.isBlank() -> "Please enter your age."
        !positiveInteger(age) -> "Please enter your age as a positive whole number."
        else -> null
    }

    // Vitals are optional; only check fields the user has chosen to fill in.
    fun health(sugar: String, pressure: String, cholesterol: String, heartRate: String): String? = when {
        sugar.isNotBlank() && !positiveDecimal(sugar) -> "Please enter a valid positive blood sugar value."
        pressure.isNotBlank() && !validBloodPressure(pressure) -> "Please enter blood pressure as two positive numbers, for example 120/80."
        cholesterol.isNotBlank() && !positiveDecimal(cholesterol) -> "Please enter a valid positive cholesterol value."
        heartRate.isNotBlank() && !positiveInteger(heartRate) -> "Please enter heart rate as a positive whole number."
        else -> null
    }

    private fun validName(value: String): Boolean = value.trim().let { name ->
        name.any { it.isLetter() } && name.all { it.isLetter() || it.isWhitespace() || it == '\'' || it == '’' || it == '-' || Character.getType(it) == Character.NON_SPACING_MARK.toInt() }
    }
    private fun positiveDecimal(value: String): Boolean {
        val normalized = value.trim().replace(',', '.')
        return normalized.matches(Regex("[0-9]+(?:\\.[0-9]+)?")) && (normalized.toDoubleOrNull()?.let { it.isFinite() && it > 0 } == true)
    }
    private fun positiveInteger(value: String): Boolean = value.trim().matches(Regex("[0-9]+")) && (value.trim().toLongOrNull()?.let { it > 0 } == true)
    private fun validBloodPressure(value: String): Boolean {
        val parts = value.trim().split('/')
        return parts.size == 2 && parts.all { positiveInteger(it) }
    }
}

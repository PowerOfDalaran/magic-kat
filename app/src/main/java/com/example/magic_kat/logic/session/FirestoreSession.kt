package com.example.magic_kat.logic.session

import com.example.magic_kat.logic.domain.Player
import com.example.magic_kat.logic.domain.UserAccount

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.QuerySnapshot
import com.google.firebase.auth.FirebaseAuth

object UserRegisterResult {
    const val SUCCESS = 0
    const val USERNAME_TAKEN = 1
    const val EMAIL_TAKEN = 2
    const val UNKNOWN_ERROR = -1
}

object FirestoreSession {

    private val firestore = FirebaseFirestore.getInstance()
    private val usersCollection = firestore.collection("users")


    fun logoutUser() {
        // Temporarily stop network
        firestore.disableNetwork()
    }

    // -------------------------
    // APP IS CLOSING / STOPPING
    // -------------------------
    fun closeSession() {
        // Stop network connection completely
        firestore.disableNetwork()
        // Optionally clear local cache
        firestore.clearPersistence()
    }

    // -------------------------
    // RESUME FIRESTORE NETWORK (if needed)
    // -------------------------
    fun resumeNetwork() {
        firestore.enableNetwork()
    }

    fun registerUser(
        user: UserAccount,
        onResult: (Int) -> Unit  // returns operation status
    ) {
        // Step 1: Check if username exists
        usersCollection
            .whereEqualTo("name", user.name)
            .get()
            .addOnSuccessListener { nameSnapshot ->
                if (!nameSnapshot.isEmpty) {
                    onResult(UserRegisterResult.USERNAME_TAKEN)
                    return@addOnSuccessListener
                }

                // Step 2: Check if email exists
                usersCollection
                    .whereEqualTo("email", user.email)
                    .get()
                    .addOnSuccessListener { emailSnapshot ->
                        if (!emailSnapshot.isEmpty) {
                            onResult(UserRegisterResult.EMAIL_TAKEN)
                            return@addOnSuccessListener
                        }

                        // Step 3: Add user (Firestore auto-generates documentId)
                        val docRef = usersCollection.document()
                        val userWithId = user.copy(
                            uid = docRef.id  // store documentId as uid
                        )

                        docRef.set(userWithId)
                            .addOnSuccessListener { onResult(UserRegisterResult.SUCCESS) }
                            .addOnFailureListener { onResult(UserRegisterResult.UNKNOWN_ERROR) }

                    }
                    .addOnFailureListener { onResult(UserRegisterResult.UNKNOWN_ERROR) }

            }
            .addOnFailureListener { onResult(UserRegisterResult.UNKNOWN_ERROR) }
    }

    fun loginUser(
        name: String,
        password: String,
        onResult: (Any) -> Unit  // returns UserAccount or -1
    ) {
        usersCollection
            .whereEqualTo("name", name)
            .whereEqualTo("password", password)
            .limit(1)
            .get()
            .addOnSuccessListener { snapshot ->
                if (!snapshot.isEmpty) {
                    val doc = snapshot.documents.first()
                    val user = UserAccount(
                        uid = doc.getString("uid") ?: "",
                        email = doc.getString("email") ?: "",
                        name = doc.getString("name") ?: "",
                        phoneNumber = doc.getString("phoneNumber") ?: "",
                        balance = doc.getDouble("balance")?.toFloat() ?: 0f,
                        password = ""
                    )
                    onResult(user)
                } else {
                    onResult(-1)
                }
            }
            .addOnFailureListener {
                onResult(-1)
            }
    }

    // -------------------------
    // UPDATE BALANCE BY UID
    // -------------------------
    fun updateBalance(
        uid: String,
        newBalance: Float,
        onSuccess: () -> Unit,
        onError: (Exception) -> Unit
    ) {
        usersCollection
            .whereEqualTo("uid", uid)
            .limit(1)
            .get()
            .addOnSuccessListener { snapshot ->
                if (!snapshot.isEmpty) {
                    snapshot.documents.first().reference
                        .update("balance", newBalance)
                        .addOnSuccessListener { onSuccess() }
                        .addOnFailureListener { onError(it) }
                } else {
                    onError(Exception("User not found"))
                }
            }
            .addOnFailureListener { onError(it) }
    }
}
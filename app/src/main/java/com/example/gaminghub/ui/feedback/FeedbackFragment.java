package com.example.gaminghub.ui.feedback;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.gaminghub.R;
import com.google.android.material.textfield.TextInputLayout;
import com.google.api.client.googleapis.auth.oauth2.GoogleCredential;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.SheetsScopes;
import com.google.api.services.sheets.v4.model.ValueRange;

import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FeedbackFragment extends Fragment {

    private TextInputLayout nameTextField, contactTextField, messageTextField;
    private EditText nameEditText, contactEditText, messageEditText;
    private RatingBar ratingBar;
    private Button submitButton;

    // --- Google Sheets Configuration ---
    private static final String SPREADSHEET_ID = "1a1EH1AFvij6SjD53X7hi3nUdD5V2uwvDw8QkGZ3vP98";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_feedback, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Initialize views
        nameTextField = view.findViewById(R.id.nameTextField);
        contactTextField = view.findViewById(R.id.contactTextField);
        messageTextField = view.findViewById(R.id.messageTextField);
        nameEditText = view.findViewById(R.id.nameEditText);
        contactEditText = view.findViewById(R.id.contactEditText);
        messageEditText = view.findViewById(R.id.messageEditText);
        ratingBar = view.findViewById(R.id.ratingBar);
        submitButton = view.findViewById(R.id.submitButton);

        submitButton.setOnClickListener(v -> {
            String name = nameEditText.getText().toString().trim();
            String contact = contactEditText.getText().toString().trim();
            float rating = ratingBar.getRating();
            String message = messageEditText.getText().toString().trim();

            if (validateInput(name, contact, message)) {
                submitButton.setEnabled(false); // Disable button to prevent double-clicks
                Toast.makeText(getContext(), "Submitting...", Toast.LENGTH_SHORT).show();
                // ** NEW: Send data to Google Sheet **
                sendFeedbackToGoogleSheet(name, contact, rating, message);
            }
        });
    }

    private void sendFeedbackToGoogleSheet(String name, String contact, float rating, String message) {
        // Network operations must run on a background thread.
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            try {
                // 1. Authenticate with the service account
                InputStream credentialsStream = getResources().openRawResource(R.raw.credentials);
                GoogleCredential credential = GoogleCredential.fromStream(credentialsStream)
                        .createScoped(Collections.singleton(SheetsScopes.SPREADSHEETS));

                // 2. Create a Sheets service instance
                Sheets sheetsService = new Sheets.Builder(
                        new NetHttpTransport(),
                        GsonFactory.getDefaultInstance(),
                        credential)
                        .setApplicationName("Gaming Hub Feedback")
                        .build();

                // 3. Define the data to be appended (must match sheet column order)
                ValueRange appendBody = new ValueRange()
                        .setValues(Collections.singletonList(
                                List.of(name, contact, String.valueOf(rating), message)
                        ));

                // 4. Specify the range. "Sheet1" is the default name. If you renamed it, change it here.
                String range = "Sheet1!A:D";

                // 5. Execute the append request
                sheetsService.spreadsheets().values()
                        .append(SPREADSHEET_ID, range, appendBody)
                        .setValueInputOption("USER_ENTERED")
                        .execute();

                // 6. Report success back to the UI thread
                handler.post(() -> {
                    Toast.makeText(getContext(), "Feedback submitted successfully!", Toast.LENGTH_LONG).show();
                    clearForm();
                    submitButton.setEnabled(true);
                });

            } catch (Exception e) {
                // Report failure back to the UI thread
                handler.post(() -> {
                    Toast.makeText(getContext(), "Submission failed. Please try again.", Toast.LENGTH_LONG).show();
                    submitButton.setEnabled(true);
                });
                e.printStackTrace(); // Log the error for debugging
            }
        });
    }

    private void clearForm() {
        nameEditText.setText("");
        contactEditText.setText("");
        messageEditText.setText("");
        ratingBar.setRating(0);
        nameTextField.setError(null);
        contactTextField.setError(null);
        messageTextField.setError(null);
    }

    private boolean validateInput(String name, String contact, String message) {
        // Clear previous errors
        nameTextField.setError(null);
        contactTextField.setError(null);
        messageTextField.setError(null);

        if (name.isEmpty()) {
            nameTextField.setError("Name cannot be empty");
            return false;
        }
        if (contact.isEmpty()) {
            contactTextField.setError("Contact cannot be empty");
            return false;
        }
        if (message.isEmpty()) {
            messageTextField.setError("Message cannot be empty");
            return false;
        }
        return true;
    }
}




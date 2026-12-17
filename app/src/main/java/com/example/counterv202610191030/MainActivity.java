package com.example.counterv202610191030;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private static final String STATE_HISTORY = "history";
    private static final String STATE_SAMPLE_INDEX = "sampleIndex";
    private static final String STATE_SENTENCES = "sentences";
    private static final String STATE_WORDS = "words";
    private static final String STATE_CHARACTERS = "characters";
    private static final String STATE_NUMBERS = "numbers";

    private TextInputLayout inputLayout;
    private TextInputEditText etInputText;
    private TextView tvSentences;
    private TextView tvWords;
    private TextView tvCharacters;
    private TextView tvNumbers;
    private TextView tvHistoryEmpty;
    private LinearLayout historyContainer;
    private ScrollView contentScroll;

    private final TextAnalyzer textAnalyzer = new TextAnalyzer();
    private final ArrayList<String> history = new ArrayList<>();
    private int sampleIndex;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputLayout = findViewById(R.id.inputLayout);
        etInputText = findViewById(R.id.etInputText);
        tvSentences = findViewById(R.id.tvSentences);
        tvWords = findViewById(R.id.tvWords);
        tvCharacters = findViewById(R.id.tvCharacters);
        tvNumbers = findViewById(R.id.tvNumbers);
        tvHistoryEmpty = findViewById(R.id.tvHistoryEmpty);
        historyContainer = findViewById(R.id.historyContainer);
        contentScroll = findViewById(R.id.contentScroll);
        Button btnCalculate = findViewById(R.id.btnCalculate);
        Button btnGenerate = findViewById(R.id.btnGenerate);

        etInputText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s != null && !s.toString().trim().isEmpty()) {
                    inputLayout.setError(null);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        btnCalculate.setOnClickListener(v -> onCalculateClicked());
        btnGenerate.setOnClickListener(v -> onGenerateClicked());

        if (savedInstanceState != null) {
            restoreState(savedInstanceState);
        }
        showHistoryEmptyState();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putStringArrayList(STATE_HISTORY, new ArrayList<>(history));
        outState.putInt(STATE_SAMPLE_INDEX, sampleIndex);
        outState.putString(STATE_SENTENCES, tvSentences.getText().toString());
        outState.putString(STATE_WORDS, tvWords.getText().toString());
        outState.putString(STATE_CHARACTERS, tvCharacters.getText().toString());
        outState.putString(STATE_NUMBERS, tvNumbers.getText().toString());
    }

    private void onCalculateClicked() {
        String input = textOf(etInputText);
        if (input.trim().isEmpty()) {
            inputLayout.setError(getString(R.string.error_empty_input));
            return;
        }

        inputLayout.setError(null);
        TextAnalyzer.Result result = textAnalyzer.analyze(input);
        showResult(result);
        appendHistory(getString(
                R.string.history_line,
                textAnalyzer.toSingleLine(input),
                result.sentences,
                result.words,
                result.characters,
                result.numbers
        ));
    }

    private void onGenerateClicked() {
        String[] samples = getResources().getStringArray(R.array.sample_sentences);
        if (samples.length == 0) {
            return;
        }
        if (sampleIndex < 0 || sampleIndex >= samples.length) {
            sampleIndex = 0;
        }
        etInputText.setText(samples[sampleIndex]);
        etInputText.setSelection(etInputText.getText().length());
        sampleIndex = (sampleIndex + 1) % samples.length;
        inputLayout.setError(null);
    }

    private void showResult(TextAnalyzer.Result result) {
        tvSentences.setText(String.valueOf(result.sentences));
        tvWords.setText(String.valueOf(result.words));
        tvCharacters.setText(String.valueOf(result.characters));
        tvNumbers.setText(String.valueOf(result.numbers));
    }

    private void appendHistory(String line) {
        history.add(line);
        historyContainer.addView(createHistoryRow(line));
        showHistoryEmptyState();
        contentScroll.post(() -> contentScroll.fullScroll(View.FOCUS_DOWN));
    }

    private void restoreState(Bundle savedInstanceState) {
        ArrayList<String> savedHistory = savedInstanceState.getStringArrayList(STATE_HISTORY);
        if (savedHistory != null) {
            history.addAll(savedHistory);
            for (String line : history) {
                historyContainer.addView(createHistoryRow(line));
            }
        }
        sampleIndex = savedInstanceState.getInt(STATE_SAMPLE_INDEX, 0);
        String placeholder = getString(R.string.result_placeholder);
        tvSentences.setText(savedInstanceState.getString(STATE_SENTENCES, placeholder));
        tvWords.setText(savedInstanceState.getString(STATE_WORDS, placeholder));
        tvCharacters.setText(savedInstanceState.getString(STATE_CHARACTERS, placeholder));
        tvNumbers.setText(savedInstanceState.getString(STATE_NUMBERS, placeholder));
    }

    private TextView createHistoryRow(String line) {
        TextView row = (TextView) getLayoutInflater().inflate(
                R.layout.item_history,
                historyContainer,
                false
        );
        row.setText(line);
        return row;
    }

    private void showHistoryEmptyState() {
        tvHistoryEmpty.setVisibility(history.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private String textOf(TextInputEditText editText) {
        return editText.getText() == null ? "" : editText.getText().toString();
    }
}

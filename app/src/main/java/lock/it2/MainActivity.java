package lock.it2;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText inputKeyword;
    private AppCompatButton btnGenerateSlogan, btnShareSloganGo, btnResetSloganGo;
    private CardView resultsCardSloganGo;
    private LinearLayout resultsListSloganGo;
    private String[] slogans;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputKeyword = findViewById(R.id.inputKeyword);
        btnGenerateSlogan = findViewById(R.id.btnGenerateSlogan);
        resultsCardSloganGo = findViewById(R.id.resultsCardSloganGo);
        resultsListSloganGo = findViewById(R.id.resultsListSloganGo);
        btnShareSloganGo = findViewById(R.id.btnShareSloganGo);
        btnResetSloganGo = findViewById(R.id.btnResetSloganGo);

        btnGenerateSlogan.setOnClickListener(v -> generateSlogans());
        btnShareSloganGo.setOnClickListener(v -> shareSlogans());
        btnResetSloganGo.setOnClickListener(v -> resetAll());
    }

    private void generateSlogans() {
        String keyword = inputKeyword.getText().toString().trim();
        if (TextUtils.isEmpty(keyword)) {
            inputKeyword.setError("Please enter a keyword or industry");
            return;
        }

        slogans = getRandomSlogans(keyword, 7);

        // Display slogans
        resultsListSloganGo.removeAllViews();
        for (String slogan : slogans) {
            TextView sloganView = new TextView(this);
            sloganView.setText(slogan);
            sloganView.setTextSize(18f);
            sloganView.setTextColor(getResources().getColor(android.R.color.black));
            sloganView.setPadding(0, 12, 0, 12);
            resultsListSloganGo.addView(sloganView);
        }

        resultsCardSloganGo.setVisibility(View.VISIBLE);
        btnShareSloganGo.setVisibility(View.VISIBLE);
    }

    // Pool of slogans with placeholders
    private static final String[] SLOGAN_TEMPLATES = new String[]{
            "%s Unleashed.",
            "Innovate with %s.",
            "%s for the Future.",
            "Empowering %s Dreams.",
            "Your %s, Your Way.",
            "Go Beyond with %s.",
            "Experience the Power of %s.",
            "Discover %s Possibilities.",
            "The Next Generation of %s.",
            "%s. Made Simple.",
            "Think %s. Think Big.",
            "Unlock %s Potential.",
            "%s. Inspired Innovation.",
            "Changing the World with %s.",
            "Make It Happen with %s.",
            "Elevate Your Business with %s.",
            "Smart Solutions for %s.",
            "Transforming %s Together.",
            "%s for Everyone.",
            "Redefining %s.",
            "Dream Big with %s.",
            "Driven by %s.",
            "Go Further with %s.",
            "Simplify Life with %s.",
            "The Future is %s.",
            "%s. Engineered for Success.",
            "Lead the Way with %s.",
            "Your Gateway to %s.",
            "Imagine %s.",
            "%s. Simply Brilliant.",
            "Inspired by %s.",
            "Unleash Your Inner %s.",
            "Built for %s.",
            "Connecting the World with %s.",
            "%s. Designed for You.",
            "Power up with %s.",
            "Bright Ideas for %s.",
            "The Art of %s.",
            "Next Level %s.",
            "Make Your Mark with %s.",
            "Be the Change with %s.",
            "Explore the World of %s.",
            "Experience Excellence in %s.",
            "Your Partner in %s.",
            "Innovation Starts with %s.",
            "%s. Your Success Story.",
            "Focus on %s.",
            "Solutions for %s.",
            "Making %s Possible.",
            "Embrace %s.",
            "Grow with %s."
    };

    private String[] getRandomSlogans(String keyword, int count) {
        List<String> pool = new ArrayList<>();
        for (String template : SLOGAN_TEMPLATES) {
            pool.add(String.format(template, keyword));
        }
        Collections.shuffle(pool);
        int limit = Math.min(count, pool.size());
        return pool.subList(0, limit).toArray(new String[0]);
    }

    private void shareSlogans() {
        if (slogans != null && slogans.length > 0) {
            StringBuilder shareText = new StringBuilder("SloganGo ideas:\n");
            for (String slogan : slogans) {
                shareText.append("- ").append(slogan).append("\n");
            }
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareText.toString());
            startActivity(Intent.createChooser(shareIntent, "Share Slogans"));
        }
    }

    private void resetAll() {
        inputKeyword.setText("");
        resultsListSloganGo.removeAllViews();
        resultsCardSloganGo.setVisibility(View.GONE);
        btnShareSloganGo.setVisibility(View.GONE);
    }
}
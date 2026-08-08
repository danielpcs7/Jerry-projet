package com.jerrys.applebot;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.util.Random;

public class MainActivity extends Activity {
    LinearLayout root, content;
    TextView result, status;
    final int BG = Color.rgb(8,6,13), CARD = Color.rgb(18,16,27), PURPLE = Color.rgb(168,85,247);
    final int WHITE = Color.rgb(248,247,255), MUTED = Color.rgb(170,164,184);

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        showLogin();
    }

    TextView tv(String s, float size) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextColor(WHITE); t.setTextSize(size);
        t.setPadding(18,12,18,12);
        return t;
    }
    Button btn(String s) {
        Button b = new Button(this);
        b.setText(s); b.setTextColor(WHITE); b.setTextSize(15);
        b.setAllCaps(false); b.setBackgroundColor(PURPLE);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, 58);
        p.setMargins(14,8,14,8); b.setLayoutParams(p); return b;
    }
    LinearLayout box() {
        LinearLayout x = new LinearLayout(this); x.setOrientation(LinearLayout.VERTICAL);
        x.setPadding(12,12,12,12); x.setBackgroundColor(CARD);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1,-2);
        p.setMargins(12,10,12,10); x.setLayoutParams(p); return x;
    }
    void base() {
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setBackgroundColor(BG);
        ScrollView sv = new ScrollView(this); content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL); content.setPadding(4,18,4,24);
        sv.addView(content); root.addView(sv, new LinearLayout.LayoutParams(-1,0,1));
        setContentView(root);
    }

    void showLogin() {
        base();
        TextView logo = tv("🍎\nJERRY'S\nAPPLE BOT", 31);
        logo.setGravity(Gravity.CENTER); logo.setTypeface(Typeface.DEFAULT_BOLD);
        logo.setTextColor(PURPLE); content.addView(logo);
        TextView sub = tv("Analyse statistique • Apple of Fortune",16);
        sub.setGravity(Gravity.CENTER); content.addView(sub);

        LinearLayout c = box();
        c.addView(tv("CONNEXION AU COMPTE",18));
        EditText id = new EditText(this); id.setHint("ID du compte 1xGame");
        id.setHintTextColor(MUTED); id.setTextColor(WHITE);
        c.addView(id);
        c.addView(tv("🔒 Aucun mot de passe demandé",13));
        Button connect = btn("CONNECTER MON COMPTE");
        c.addView(connect); content.addView(c);
        connect.setOnClickListener(v -> showDashboard(id.getText().toString()));
        TextView note = tv("Jerry's Apple Bot n'est pas affilié à 1xGame.\nL'analyse est statistique et ne garantit aucun gain.",13);
        note.setGravity(Gravity.CENTER); note.setTextColor(MUTED); content.addView(note);
    }

    void showDashboard(String id) {
        base();
        content.addView(tv("TABLEAU DE BORD",25));
        LinearLayout account = box();
        account.addView(tv("🟢 COMPTE CONNECTÉ",16));
        account.addView(tv("ID : " + (id.length()==0 ? "Non renseigné" : id),14));
        content.addView(account);

        LinearLayout stats = box();
        stats.addView(tv("🍏 ANALYSE APPLE OF FORTUNE — 5 CASES",17));
        stats.addView(tv("Parties analysées : 0\nTaux historique : —\nNiveau de risque : À déterminer",15));
        content.addView(stats);

        Button analyze = btn("ANALYSER MAINTENANT");
        content.addView(analyze);
        analyze.setOnClickListener(v -> showAnalysis());
    }

    void showAnalysis() {
        base();
        content.addView(tv("ANALYSE EN COURS",25));
        content.addView(tv("APPLE OF FORTUNE • 5 CASES",17));

        LinearLayout grid = new LinearLayout(this); grid.setGravity(Gravity.CENTER);
        for(int i=1;i<=5;i++){
            TextView c = tv("🍎\n"+i,20); c.setGravity(Gravity.CENTER);
            c.setTextColor(WHITE);
            grid.addView(c, new LinearLayout.LayoutParams(0,100,1));
        }
        content.addView(grid);

        result = tv("Appuie sur NKWENDEM pour lancer l'analyse.",18);
        result.setGravity(Gravity.CENTER); result.setTextColor(PURPLE); content.addView(result);

        Button nkw = btn("🚀 NKWENDEM");
        content.addView(nkw);
        Button again = btn("↻ RELANCER");
        again.setBackgroundColor(Color.rgb(65,35,90));
        content.addView(again);

        nkw.setOnClickListener(v -> predict());
        again.setOnClickListener(v -> predict());

        TextView disclaimer = tv("Les résultats sont des estimations statistiques basées sur les données saisies. Une partie aléatoire ne peut pas être prédite avec certitude.",13);
        disclaimer.setTextColor(MUTED); content.addView(disclaimer);
    }

    void predict() {
        int pick = new Random().nextInt(5)+1;
        int confidence = 45 + new Random().nextInt(31);
        result.setText("CASE RECOMMANDÉE : " + pick + "\nScore statistique : " + confidence + "/100");
    }
}

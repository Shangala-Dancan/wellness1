package com.example.mambashangala

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {
        var mInterstitialAd: InterstitialAd?=null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)



//        initialize the mobile ad
        MobileAds.initialize(this)
        val adview=findViewById<AdView>(R.id.adview)
        val adrequest= AdRequest.Builder().build()
        adview.loadAd(adrequest)

//        call the load function
        loadInterstitialAd()



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val meditation=findViewById<Button>(R.id.medication)
        val recipes=findViewById<Button>(R.id.healthy_recipes)
        val nutrition=findViewById<Button>(R.id.nutrition)


//


        recipes.setOnClickListener {
            val intent= Intent(this, HealhtyRecipes::class.java)
            startActivity(intent)
            showInterstitiaAd()
        }
        nutrition.setOnClickListener {
            val intent= Intent(this, Nutrition::class.java)
            startActivity(intent)
        }
    }

//    create a function to load the ad
fun loadInterstitialAd(){
//request ad
    val adrequest= AdRequest.Builder().build()

    InterstitialAd.load(this,
        "ca-app-pub-3940256099942544/1033173712",
        adrequest,
        object : InterstitialAdLoadCallback(){
            override fun onAdLoaded(ad: InterstitialAd) {
                mInterstitialAd=ad
            }

            override fun onAdFailedToLoad(error: LoadAdError) {
                mInterstitialAd=null

            }
        }
        )
}

//    create the show ad function
    fun showInterstitiaAd(){
        if (mInterstitialAd!=null){
            mInterstitialAd?.show(this)
        }
    }
}
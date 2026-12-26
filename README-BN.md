# EarnMaster Pro — মোবাইল থেকে Cloud APK Build

এই ZIP-এ আপনার দেওয়া `index.html`-এর ডিজাইন/ফিচার রেখে Start.io Rewarded Video-এর Capacitor native bridge এবং GitHub Actions workflow রাখা হয়েছে। Android SDK/Gradle কম্পিউটারে ইনস্টল করতে হবে না; GitHub-এর cloud runner APK build করবে।

## মোবাইল দিয়ে APK বানানোর ধাপ
1. ZIP ফোনে Extract করুন। ভিতরের `earnmaster-capacitor` ফোল্ডারের সব ফাইল/ফোল্ডার GitHub repository-তে আপলোড করুন (ZIP ফাইলটিকে শুধু repository-তে রাখলে হবে না; Extract করা contents upload করতে হবে)।
2. https://github.com/new খুলে নতুন repository বানান। Private রাখাই ভালো। নাম দিন `earnmaster-pro-startio`।
3. Repository-তে **Add file → Upload files** দিয়ে Extract করা project-এর সব contents upload করে **Commit changes** করুন। `.github/workflows/android-apk.yml` ফাইলটি অবশ্যই `.github/workflows/` পথেই থাকতে হবে।
4. Repository-র **Actions** tab খুলুন। `Build EarnMaster Pro APK` workflow নির্বাচন করে **Run workflow** চাপুন। প্রথমবার workflow enable করতে বললে enable করুন।
5. Build শেষ হলে সবুজ **Success** দেখাবে। ওই run খুলে নিচে **Artifacts** থেকে `EarnMaster-Pro-debug-apk` ডাউনলোড করুন।
6. ZIP extract করে `app-debug.apk` ফোনে install করুন। Android চাইলে এই browser/file manager-এর জন্য **Install unknown apps** অনুমতি দিন।

## কী কী ফাইল আছে
- `www/index.html` — আপনার মূল EarnMaster Pro UI; rewarded video flow native plugin-এ যুক্ত।
- `native/android/.../MainActivity.java` — Capacitor plugin registration।
- `native/android/.../StartIoRewardedPlugin.java` — Start.io SDK rewarded video bridge।
- `.github/workflows/android-apk.yml` — cloud build workflow।
- `capacitor.config.ts` — app id `com.earnmaster.pro`, webDir `www`।

## গুরুত্বপূর্ণ
- Start.io App ID: `211138601`। বিজ্ঞাপন আসা publisher account/app approval, ad fill, policy ও network availability-এর ওপর নির্ভর করে; build সফল হলেই live ad নিশ্চিত নয়।
- Debug APK পরীক্ষার জন্য। Release APK signing আলাদা ধাপ।
- এই প্রকল্পের পুরোনো shared Supabase JSON/local balance architecture আগের মতোই রাখা হয়েছে; তাই client-side reward/balance production cash payout-এর জন্য নিরাপদ নয়। বাস্তব টাকা দেওয়ার আগে server-side reward verification, Supabase Auth + RLS এবং transaction ledger লাগবে।
- Start.io নির্দেশনা: https://support.start.io/hc/en-us/articles/360014774799-Integration-via-Maven
- Capacitor Android নির্দেশনা: https://capacitorjs.com/docs/android

# Secure Messenger • JavaFX UI demo

## التشغيل على Kali
فك الضغط وافتح Terminal داخل المجلد الذي يحتوي على pom.xml ثم نفّذ
```bash
bash start.sh
```
تحتاج JDK 17 أو أحدث وMaven وبيئة سطح مكتب. إذا لم تكن مثبتة
```bash
sudo apt update
sudo apt install default-jdk maven
```
يحتاج Maven إلى الإنترنت في أول تشغيل لتنزيل المكتبات. لا يحتاج التطبيق إلى IP أو جهاز آخر.
في IntelliJ افتح pom.xml واختر JDK 17 أو أحدث، ثم شغّل الأمر التالي في Terminal
```bash
mvn clean javafx:run
```

## تجربة الواجهة
- انتقل بين الخيارات بالتمرير الأفقي أو عجلة الفأرة أو مفاتيح الأسهم، واضغط Enter أو Space للاختيار.
- عند اختيار Caesar تصبح الشارة برتقالية، وعند ChaCha20 تمتلئ أربع خانات. الإعداد الأول AES-256.
- زر الترس يعرض معلومات الوضع التجريبي. زر الإرسال وEnter يضيفان الرسائل محليًا وتُحذف عند إغلاق البرنامج.
- عنوان Bob والقفل وأوقات التشفير ونصوص المخرجات أمثلة ثابتة. لا تدخل بيانات حساسة. لا يوجد تشفير أو اتصال حقيقي في هذه النسخة.
- تبقى البطاقة مرتبطة بالنص التعليمي الثابت. الرسائل الجديدة تحمل عبارة local demo.
- يحتوي report على التقرير وملف Overleaf، ويحتوي evidence على صور الاختبار ومخرجات Maven وفحص الألوان.

## Implementation notes
The numeric 440 x 860 specification takes precedence over the shorter reference image. The flexible chat area uses the available height. Circle centers follow window dimensions, while radii and grid spacing stay fixed. Algorithm timing labels are supplied demo strings, never measurements. The CSS uses hair spaces for uppercase label tracking. Icon paths are native SVGPath nodes. An EncryptionResult record provides the return type for CryptoService. The only dependencies are JavaFX and Maven tooling.

The Linux run used Java 21 with Java 17 source/target compatibility and JavaFX 17.0.12. Javac issued a module-path warning for source 17. The builds succeeded. Network exchange, cryptographic processing, real performance measurements and a two-computer test are outside this UI build.

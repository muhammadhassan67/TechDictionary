package com.techdictionary.data

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class WordDatabase(private val context: Context) {

    private val sharedPrefs = context.getSharedPreferences(
        "tech_dictionary_prefs", Context.MODE_PRIVATE
    )

    private val gson = Gson()

    // Favourites save karna
    fun saveFavourite(wordId: Int) {
        val favourites = getFavouriteIds().toMutableSet()
        favourites.add(wordId)
        sharedPrefs.edit()
            .putStringSet("favourites", favourites.map { it.toString() }.toSet())
            .apply()
    }

    // Favourite hatana
    fun removeFavourite(wordId: Int) {
        val favourites = getFavouriteIds().toMutableSet()
        favourites.remove(wordId)
        sharedPrefs.edit()
            .putStringSet("favourites", favourites.map { it.toString() }.toSet())
            .apply()
    }

    // Favourite IDs lena
    fun getFavouriteIds(): Set<Int> {
        val stringSet = sharedPrefs.getStringSet("favourites", emptySet()) ?: emptySet()
        return stringSet.map { it.toInt() }.toSet()
    }

    // Check karna ke word favourite hai ya nahi
    fun isFavourite(wordId: Int): Boolean {
        return getFavouriteIds().contains(wordId)
    }

    // Saare words lena — alphabet ke hisaab se
    fun getWordsByAlphabet(alphabet: Char): List<TechWord> {
        return getAllWords()
            .filter { it.alphabet == alphabet.uppercaseChar() }
            .map { it.copy(isFavourite = isFavourite(it.id)) }
    }

    // Search karna
    fun searchWords(query: String): List<TechWord> {
        if (query.isEmpty()) return emptyList()
        return getAllWords()
            .filter { it.word.contains(query, ignoreCase = true) }
            .map { it.copy(isFavourite = isFavourite(it.id)) }
    }

    // Favourite words lena
    fun getFavouriteWords(): List<TechWord> {
        val favouriteIds = getFavouriteIds()
        return getAllWords()
            .filter { favouriteIds.contains(it.id) }
            .map { it.copy(isFavourite = true) }
    }

    // Word by ID lena
    fun getWordById(id: Int): TechWord? {
        return getAllWords()
            .find { it.id == id }
            ?.copy(isFavourite = isFavourite(id))
    }

    // Saare words ki master list
    fun getAllWords(): List<TechWord> {
        return listOf(
            // ===== A =====
            TechWord(1, "Algorithm", 'A', "الگورتھم - مسئلہ حل کرنے کا طریقہ", "Algorithm ایک step-by-step طریقہ کار ہے جو کسی مسئلے کو حل کرنے کے لیے استعمال ہوتا ہے۔ جیسے کھانا پکانے کی ترکیب میں ہر قدم لکھا ہوتا ہے، اسی طرح algorithm میں ہر کام کی ترتیب ہوتی ہے۔"),
            TechWord(2, "API", 'A', "اے پی آئی - دو سافٹ ویئر کے درمیان رابطہ", "API یعنی Application Programming Interface ایک طریقہ ہے جس سے دو مختلف سافٹ ویئر آپس میں بات کرتے ہیں۔ جیسے ویٹر ریسٹورنٹ اور مہمان کے درمیان رابطہ کرتا ہے۔"),
            TechWord(3, "Array", 'A', "ارے - ایک جیسی چیزوں کی فہرست", "Array ایک data structure ہے جس میں ایک ہی قسم کی چیزیں ترتیب سے رکھی جاتی ہیں۔ جیسے ایک قطار میں کھڑے طلباء جن کے نمبر 0 سے شروع ہوتے ہیں۔"),
            TechWord(4, "Abstraction", 'A', "تجرید - پیچیدہ چیز کو آسان بنانا", "Abstraction کا مطلب ہے کسی پیچیدہ چیز کی صرف ضروری تفصیلات دکھانا اور باقی چھپا دینا۔ جیسے گاڑی چلاتے وقت آپ کو انجن کی تفصیل نہیں پتہ ہونی چاہیے۔"),
            TechWord(5, "Agile", 'A', "ایجائل - لچکدار سافٹ ویئر ڈویلپمنٹ", "Agile ایک software development طریقہ کار ہے جس میں کام چھوٹے حصوں میں کیا جاتا ہے اور ہر مرحلے پر feedback لیا جاتا ہے۔"),
            TechWord(6, "Authentication", 'A', "تصدیق - شناخت ثابت کرنا", "Authentication وہ عمل ہے جس میں کوئی شخص یا سسٹم اپنی شناخت ثابت کرتا ہے۔ جیسے پاسورڈ ڈال کر لاگ ان کرنا۔"),
            TechWord(7, "Authorization", 'A', "اجازت - کیا کرنے کی اجازت ہے", "Authorization یہ طے کرتا ہے کہ کسی تصدیق شدہ شخص کو کیا کرنے کی اجازت ہے۔ جیسے admin سب کچھ کر سکتا ہے لیکن عام user صرف اپنا data دیکھ سکتا ہے۔"),
            TechWord(8, "Automation", 'A', "خودکاری - کام کا خود بخود ہونا", "Automation وہ عمل ہے جس میں کام انسانی مداخلت کے بغیر خود بخود ہوتا ہے۔ جیسے ہر رات خود بخود backup لینا۔"),
            TechWord(9, "Architecture", 'A', "ڈھانچہ - سسٹم کی بنیادی ساخت", "Software Architecture کسی سسٹم کا اعلیٰ سطحی ڈیزائن ہے جو بتاتا ہے کہ مختلف حصے آپس میں کیسے جڑے ہیں۔"),
            TechWord(10, "Asynchronous", 'A', "غیر ہم وقتی - ایک ساتھ نہ ہونے والا", "Asynchronous programming میں کام ایک ترتیب سے نہیں ہوتے۔ ایک کام شروع ہو کر پس منظر میں چلتا رہتا ہے اور پروگرام آگے بڑھتا رہتا ہے۔"),
            TechWord(11, "Agile Scrum", 'A', "اسکرم - ٹیم ورک کا طریقہ", "Scrum ایک Agile framework ہے جس میں کام کو sprints میں تقسیم کیا جاتا ہے اور روزانہ مختصر میٹنگ ہوتی ہے۔"),
            TechWord(12, "Annotation", 'A', "تشریح - کوڈ پر نشان", "Annotation کوڈ میں metadata شامل کرنے کا طریقہ ہے۔ یہ compiler یا runtime کو اضافی معلومات دیتا ہے۔"),
            TechWord(13, "Ajax", 'A', "ایجکس - صفحہ reload کیے بغیر data لینا", "Ajax ایک technique ہے جس سے webpage پورا reload ہوئے بغیر server سے data لیا جا سکتا ہے۔"),
            TechWord(14, "Anchor Tag", 'A', "اینکر ٹیگ - ویب لنک", "HTML میں anchor tag سے links بنائے جاتے ہیں۔ یہ صارف کو ایک صفحے سے دوسرے صفحے پر لے جاتا ہے۔"),
            TechWord(15, "Access Control", 'A', "رسائی کنٹرول - کون کیا دیکھ سکتا ہے", "Access Control وہ نظام ہے جو طے کرتا ہے کہ کون سا صارف کون سا data یا resource استعمال کر سکتا ہے۔"),
            TechWord(16, "Agile Methodology", 'A', "چست طریقہ کار", "Software development کا وہ طریقہ جس میں flexibility اور customer feedback کو اہمیت دی جاتی ہے۔"),
            TechWord(17, "Application", 'A', "ایپلیکیشن - سافٹ ویئر پروگرام", "Application ایک سافٹ ویئر پروگرام ہے جو کسی خاص کام کے لیے بنایا گیا ہو۔ جیسے WhatsApp یا Calculator۔"),
            TechWord(18, "Attribute", 'A', "خصوصیت - کسی چیز کی صفت", "Attribute کسی object یا HTML element کی خصوصیت ہوتی ہے۔ جیسے HTML میں color یا size attribute۔"),
            TechWord(19, "Assembly Language", 'A', "اسمبلی زبان - مشین کے قریب زبان", "Assembly Language ایک low-level programming language ہے جو machine code کے بہت قریب ہے اور processor کو براہ راست ہدایات دیتی ہے۔"),
            TechWord(20, "Availability", 'A', "دستیابی - سسٹم کا چلتے رہنا", "Availability کا مطلب ہے کہ کوئی سسٹم یا سروس کتنے وقت تک بغیر رکاوٹ کے کام کرتی ہے۔ 99.9% availability بہت اچھی مانی جاتی ہے۔"),

            // ===== B =====
            TechWord(21, "Backend", 'B', "بیک اینڈ - سرور کا حصہ", "Backend وہ حصہ ہے جو صارف کو نہیں دکھتا۔ اس میں server، database اور business logic شامل ہیں۔"),
            TechWord(22, "Bug", 'B', "بگ - کوڈ میں غلطی", "Bug کوڈ میں ایسی غلطی ہے جو پروگرام کو غلط طریقے سے چلاتی ہے۔ پہلا bug ایک اصل کیڑا تھا جو کمپیوٹر میں پھنس گیا تھا۔"),
            TechWord(23, "Bandwidth", 'B', "بینڈوتھ - ڈیٹا گزرنے کی گنجائش", "Bandwidth وہ زیادہ سے زیادہ data ہے جو ایک مقررہ وقت میں network سے گزر سکتا ہے۔ جیسے پانی کے پائپ کی چوڑائی۔"),
            TechWord(24, "Boolean", 'B', "بولین - سچ یا جھوٹ", "Boolean ایک data type ہے جس کی صرف دو قدریں ہوتی ہیں: true یا false۔ یہ فیصلے کرنے کے لیے استعمال ہوتا ہے۔"),
            TechWord(25, "Binary", 'B', "بائنری - صفر اور ایک کی زبان", "Binary وہ نمبر system ہے جس میں صرف 0 اور 1 استعمال ہوتے ہیں۔ کمپیوٹر سب کچھ binary میں سمجھتا ہے۔"),
            TechWord(26, "Blockchain", 'B', "بلاک چین - محفوظ ڈیٹا زنجیر", "Blockchain ایک distributed database ہے جس میں data blocks کی زنجیر ہوتی ہے۔ ہر block میں پچھلے block کا hash ہوتا ہے جو اسے محفوظ بناتا ہے۔"),
            TechWord(27, "Browser", 'B', "براؤزر - انٹرنیٹ دیکھنے کا ٹول", "Browser وہ سافٹ ویئر ہے جو انٹرنیٹ پر websites دکھاتا ہے۔ جیسے Chrome، Firefox۔"),
            TechWord(28, "Build", 'B', "بلڈ - کوڈ کو چلانے کے قابل بنانا", "Build وہ عمل ہے جس میں source code کو compile کر کے چلانے کے قابل پروگرام بنایا جاتا ہے۔"),
            TechWord(29, "Buffer", 'B', "بفر - عارضی ڈیٹا ذخیرہ", "Buffer ایک عارضی جگہ ہے جہاں data کچھ دیر کے لیے رکھا جاتا ہے جب تک اسے آگے نہیں بھیجا جاتا۔"),
            TechWord(30, "Byte", 'B', "بائٹ - ڈیٹا کی اکائی", "Byte ڈیٹا کی بنیادی اکائی ہے جو 8 bits سے بنتی ہے۔ ایک حرف کو store کرنے کے لیے عموماً ایک byte کافی ہوتی ہے۔"),
            TechWord(31, "Breakpoint", 'B', "بریک پوائنٹ - کوڈ روکنے کی جگہ", "Breakpoint وہ جگہ ہے جہاں debugger پروگرام کو روک دیتا ہے تاکہ programmer اس وقت کی state دیکھ سکے۔"),
            TechWord(32, "Branch", 'B', "برانچ - کوڈ کی الگ لائن", "Branch version control میں کوڈ کی ایک الگ copy ہے جہاں نئے features بنائے جاتے ہیں بغیر main code کو متاثر کیے۔"),
            TechWord(33, "Bootstrap", 'B', "بوٹسٹریپ - ویب ڈیزائن فریم ورک", "Bootstrap ایک CSS framework ہے جو خوبصورت اور responsive websites بنانے میں مدد دیتا ہے۔"),
            TechWord(34, "Big Data", 'B', "بگ ڈیٹا - بہت بڑا ڈیٹا", "Big Data بہت زیادہ مقدار میں ڈیٹا ہے جسے عام tools سے process نہیں کیا جا سکتا۔ Facebook روزانہ ارب ہا data points جمع کرتا ہے۔"),
            TechWord(35, "Bit", 'B', "بٹ - ڈیٹا کا سب سے چھوٹا ٹکڑا", "Bit ڈیٹا کی سب سے چھوٹی اکائی ہے جس کی قدر 0 یا 1 ہوتی ہے۔ 8 bits مل کر ایک byte بناتے ہیں۔"),
            TechWord(36, "Bash", 'B', "بیش - لینکس کمانڈ زبان", "Bash ایک command line interpreter ہے جو Linux اور Mac میں استعمال ہوتا ہے۔ اس سے commands لکھ کر کمپیوٹر کو ہدایات دی جاتی ہیں۔"),
            TechWord(37, "Base Class", 'B', "بیس کلاس - بنیادی کلاس", "Base Class وہ class ہے جس سے دوسری classes کو properties اور methods وراثت میں ملتے ہیں۔"),
            TechWord(38, "Backup", 'B', "بیک اپ - ڈیٹا کی محفوظ نقل", "Backup ڈیٹا کی وہ copy ہے جو کسی حادثے کی صورت میں استعمال ہو سکے۔"),
            TechWord(39, "Batch Processing", 'B', "بیچ پروسیسنگ - اکٹھے کام کرنا", "Batch Processing میں کام ایک ساتھ جمع کر کے بعد میں process کیے جاتے ہیں۔ جیسے رات کو سب کی تنخواہیں ایک ساتھ کاٹنا۔"),
            TechWord(40, "Bluetooth", 'B', "بلوٹوتھ - قریبی وائرلیس رابطہ", "Bluetooth ایک wireless technology ہے جو قریبی devices کو آپس میں connect کرتی ہے۔"),

            // ===== C =====
            TechWord(41, "Cache", 'C', "کیش - تیز رفتار عارضی میموری", "Cache ایک تیز رفتار memory ہے جہاں اکثر استعمال ہونے والا data رکھا جاتا ہے تاکہ جلدی access ہو سکے۔"),
            TechWord(42, "Class", 'C', "کلاس - object کا خاکہ", "Class ایک blueprint ہے جس سے objects بنائے جاتے ہیں۔ جیسے گھر کا نقشہ — ایک نقشے سے کئی گھر بن سکتے ہیں۔"),
            TechWord(43, "Cloud Computing", 'C', "کلاؤڈ کمپیوٹنگ - انٹرنیٹ پر کمپیوٹنگ", "Cloud Computing میں computing resources انٹرنیٹ کے ذریعے استعمال کیے جاتے ہیں بجائے اپنے computer کے۔"),
            TechWord(44, "Compiler", 'C', "کمپائلر - کوڈ کا ترجمان", "Compiler پروگرامنگ زبان کو machine language میں تبدیل کرتا ہے تاکہ کمپیوٹر اسے سمجھ سکے۔"),
            TechWord(45, "Constructor", 'C', "کنسٹرکٹر - object بنانے کا طریقہ", "Constructor وہ خاص method ہے جو class سے object بنانے پر خود بخود چلتا ہے۔"),
            TechWord(46, "CPU", 'C', "سی پی یو - کمپیوٹر کا دماغ", "CPU یعنی Central Processing Unit کمپیوٹر کا دماغ ہے جو سب حسابات کرتا ہے۔"),
            TechWord(47, "CSS", 'C', "سی ایس ایس - ویب ڈیزائن زبان", "CSS یعنی Cascading Style Sheets وہ زبان ہے جو websites کو خوبصورت بناتی ہے — رنگ، سائز، layout سب CSS سے۔"),
            TechWord(48, "Cybersecurity", 'C', "سائبر سیکیورٹی - ڈیجیٹل حفاظت", "Cybersecurity computers اور networks کو attacks سے بچانے کا علم اور عمل ہے۔"),
            TechWord(49, "Callback", 'C', "کال بیک - بعد میں چلنے والا فنکشن", "Callback وہ function ہے جو کسی دوسرے function کو بطور argument دیا جاتا ہے اور بعد میں چلایا جاتا ہے۔"),
            TechWord(50, "Commit", 'C', "کمٹ - تبدیلی محفوظ کرنا", "Commit Git میں تبدیلیاں محفوظ کرنے کا عمل ہے۔ ہر commit ایک snapshot ہوتا ہے۔"),
            TechWord(51, "Container", 'C', "کنٹینر - الگ ماحول", "Container ایک الگ environment ہے جس میں application اپنی dependencies کے ساتھ چلتی ہے۔ Docker containers مشہور ہیں۔"),
            TechWord(52, "CRUD", 'C', "کرڈ - بنیادی database عمل", "CRUD یعنی Create Read Update Delete — یہ database کے چار بنیادی کام ہیں۔"),
            TechWord(53, "CLI", 'C', "سی ایل آئی - کمانڈ لائن انٹرفیس", "CLI یعنی Command Line Interface وہ طریقہ ہے جس میں text commands لکھ کر کمپیوٹر سے کام کرایا جاتا ہے۔"),
            TechWord(54, "Concurrency", 'C', "بیک وقت عمل - ایک ساتھ کئی کام", "Concurrency کا مطلب ہے ایک ہی وقت میں کئی کام کرنا یا ان کا تاثر دینا۔"),
            TechWord(55, "Cryptography", 'C', "خفیہ نویسی - ڈیٹا چھپانا", "Cryptography data کو encode کرنے کی سائنس ہے تاکہ صرف مطلوبہ شخص اسے پڑھ سکے۔"),
            TechWord(56, "Code Review", 'C', "کوڈ جائزہ - ساتھی کا کوڈ دیکھنا", "Code Review میں ایک developer دوسرے کا کوڈ پڑھتا اور جانچتا ہے تاکہ غلطیاں ڈھونڈی جا سکیں۔"),
            TechWord(57, "Coupling", 'C', "جڑاؤ - modules کا باہمی انحصار", "Coupling بتاتا ہے کہ modules ایک دوسرے پر کتنا انحصار کرتے ہیں۔ کم coupling بہتر ہے۔"),
            TechWord(58, "CI/CD", 'C', "مسلسل انضمام اور ترسیل", "CI/CD یعنی Continuous Integration/Continuous Deployment — کوڈ کو خودکار طریقے سے test اور deploy کرنا۔"),
            TechWord(59, "CDN", 'C', "سی ڈی این - تیز مواد کی ترسیل", "CDN یعنی Content Delivery Network — دنیا بھر میں servers کا جال جو users کو قریب ترین server سے content دیتا ہے۔"),
            TechWord(60, "Cookie", 'C', "کوکی - browser میں محفوظ معلومات", "Cookie browser میں محفوظ چھوٹا data ہے جو website کو آپ کو یاد رکھنے میں مدد دیتا ہے۔"),

            // ===== D =====
            TechWord(61, "Database", 'D', "ڈیٹا بیس - منظم ڈیٹا ذخیرہ", "Database ایک منظم collection ہے جس میں data محفوظ کیا جاتا ہے اور آسانی سے access کیا جا سکتا ہے۔"),
            TechWord(62, "Debugging", 'D', "ڈیبگنگ - غلطی ڈھونڈنا", "Debugging وہ عمل ہے جس میں code میں غلطیاں ڈھونڈ کر ٹھیک کی جاتی ہیں۔"),
            TechWord(63, "Deployment", 'D', "تعیناتی - سافٹ ویئر چلانے کے لیے لگانا", "Deployment وہ عمل ہے جس میں software کو production environment میں install کیا جاتا ہے تاکہ users استعمال کر سکیں۔"),
            TechWord(64, "Docker", 'D', "ڈاکر - container platform", "Docker ایک platform ہے جو applications کو containers میں چلاتا ہے۔ ایک ہی application مختلف computers پر یکساں چلتی ہے۔"),
            TechWord(65, "DOM", 'D', "ڈوم - ویب صفحے کا ڈھانچہ", "DOM یعنی Document Object Model — browser کا وہ طریقہ جس سے HTML کو objects کے طور پر represent کیا جاتا ہے۔"),
            TechWord(66, "Data Structure", 'D', "ڈیٹا ڈھانچہ - data منظم کرنے کا طریقہ", "Data Structure data کو منظم کرنے کا طریقہ ہے۔ Array، Stack، Queue، Tree سب data structures ہیں۔"),
            TechWord(67, "DevOps", 'D', "ڈیو اوپس - ڈویلپمنٹ اور آپریشنز", "DevOps development اور operations teams کو آپس میں ملانے کی practice ہے تاکہ software تیزی سے deliver ہو۔"),
            TechWord(68, "DNS", 'D', "ڈی این ایس - ویب ایڈریس ترجمان", "DNS یعنی Domain Name System — یہ domain names کو IP addresses میں تبدیل کرتا ہے۔"),
            TechWord(69, "DRY Principle", 'D', "ڈرائی اصول - دہرانا نہیں", "DRY یعنی Don't Repeat Yourself — کوڈ میں ایک ہی چیز بار بار نہ لکھو، function بناؤ۔"),
            TechWord(70, "Dynamic Programming", 'D', "متحرک پروگرامنگ - مسائل کا ذہین حل", "Dynamic Programming پیچیدہ مسائل کو چھوٹے حصوں میں تقسیم کر کے حل کرنے کا طریقہ ہے۔"),
            TechWord(71, "Data Mining", 'D', "ڈیٹا کان کنی - ڈیٹا سے معلومات نکالنا", "Data Mining بڑے data sets سے مفید patterns اور معلومات نکالنے کا عمل ہے۔"),
            TechWord(72, "Dependency", 'D', "انحصار - دوسرے کوڈ پر انحصار", "Dependency وہ external library یا module ہے جس پر آپ کا code چلنے کے لیے انحصار کرتا ہے۔"),
            TechWord(73, "Design Pattern", 'D', "ڈیزائن پیٹرن - مسائل کا جانا پہچانا حل", "Design Pattern عام سافٹ ویئر مسائل کے جانے پہچانے حل ہیں جو بار بار استعمال کیے جا سکتے ہیں۔"),
            TechWord(74, "Documentation", 'D', "دستاویز سازی - کوڈ کی وضاحت", "Documentation وہ تحریری وضاحت ہے جو بتاتی ہے کہ code کیا کرتا ہے اور کیسے استعمال کرنا ہے۔"),
            TechWord(75, "Data Type", 'D', "ڈیٹا قسم - ڈیٹا کی نوعیت", "Data Type بتاتا ہے کہ variable میں کس قسم کا data ہے — جیسے integer، string، boolean۔"),
            TechWord(76, "Deadlock", 'D', "تعطل - ایک دوسرے کا انتظار", "Deadlock وہ صورتحال ہے جب دو processes ایک دوسرے کا انتظار کر رہی ہوں اور کوئی بھی آگے نہ بڑھ سکے۔"),
            TechWord(77, "Desktop App", 'D', "ڈیسک ٹاپ ایپ - کمپیوٹر کا سافٹ ویئر", "Desktop Application وہ software ہے جو computer پر install ہو کر چلتا ہے، نہ کہ browser میں۔"),
            TechWord(78, "DRY Run", 'D', "خشک دوڑ - اصل سے پہلے مشق", "Dry Run کسی عمل کو اصل execute کیے بغیر جانچنا ہے تاکہ غلطیاں پہلے پکڑی جا سکیں۔"),
            TechWord(79, "Default", 'D', "ڈیفالٹ - فیصلہ نہ کرنے پر خودکار قدر", "Default وہ قدر ہے جو استعمال ہوتی ہے جب کوئی اور قدر نہ دی جائے۔"),
            TechWord(80, "Directive", 'D', "ہدایت - فریم ورک کی خاص command", "Directive framework کی وہ خاص command ہے جو HTML کو اضافی طاقت دیتی ہے۔ Angular کے directives مشہور ہیں۔"),

            // ===== E =====
            TechWord(81, "Encryption", 'E', "خفیہ کاری - ڈیٹا کو چھپانا", "Encryption data کو ایک ایسی شکل میں بدلتا ہے جسے صرف مخصوص key سے ہی پڑھا جا سکے۔"),
            TechWord(82, "Exception", 'E', "استثناء - غیر معمولی صورتحال", "Exception وہ غیر معمولی صورتحال ہے جو program کو روک سکتی ہے۔ Try-catch سے handle کیا جاتا ہے۔"),
            TechWord(83, "Execution", 'E', "عمل درآمد - کوڈ کا چلنا", "Execution وہ عمل ہے جس میں computer instructions کو چلاتا ہے۔"),
            TechWord(84, "Endpoint", 'E', "اختتامی نقطہ - API کا پتہ", "Endpoint API کا وہ URL ہے جہاں requests بھیجی جاتی ہیں۔"),
            TechWord(85, "Environment", 'E', "ماحول - سافٹ ویئر چلانے کی جگہ", "Environment وہ جگہ ہے جہاں software چلتا ہے — جیسے development، testing، production۔"),
            TechWord(86, "Event", 'E', "واقعہ - کچھ ہونا", "Event وہ عمل ہے جس پر code رد عمل دیتا ہے — جیسے button click، keyboard press۔"),
            TechWord(87, "Error Handling", 'E', "خرابی سنبھالنا", "Error Handling وہ code ہے جو غلطیوں سے نمٹتا ہے تاکہ program crash نہ کرے۔"),
            TechWord(88, "ETL", 'E', "ای ٹی ایل - ڈیٹا منتقلی کا عمل", "ETL یعنی Extract Transform Load — ایک جگہ سے data نکال کر، تبدیل کر کے، دوسری جگہ ڈالنا۔"),
            TechWord(89, "Encapsulation", 'E', "سمیٹنا - data اور method اکٹھے رکھنا", "Encapsulation OOP کا اصول ہے جس میں data اور اس پر کام کرنے والے methods ایک ہی class میں بند ہوتے ہیں۔"),
            TechWord(90, "Extension", 'E', "توسیع - اضافی صلاحیت", "Extension کسی software میں اضافی functionality شامل کرنے والا plugin ہے۔"),
            TechWord(91, "ERP", 'E', "ای آر پی - کاروباری انتظام سافٹ ویئر", "ERP یعنی Enterprise Resource Planning — بڑی کمپنیوں کے تمام کاموں کو ایک سافٹ ویئر میں منظم کرنا۔"),
            TechWord(92, "Ethernet", 'E', "ایتھرنیٹ - تاری نیٹ ورک", "Ethernet تار سے computers کو network سے جوڑنے کی technology ہے۔"),
            TechWord(93, "Emulator", 'E', "نقالی کرنے والا - دوسرے device کی نقل", "Emulator ایک software ہے جو ایک device کو دوسرے device کی طرح کام کرواتا ہے۔"),
            TechWord(94, "Enum", 'E', "اینم - مقررہ قدروں کا مجموعہ", "Enum ایک special data type ہے جس میں مقررہ values کا set ہوتا ہے۔ جیسے دن کے نام۔"),
            TechWord(95, "Expression", 'E', "اظہار - قدر دینے والا کوڈ", "Expression وہ code ہے جو کوئی قدر واپس کرتا ہے۔ جیسے 2 + 3 ایک expression ہے۔"),
            TechWord(96, "ES6", 'E', "ای ایس سکس - جدید JavaScript", "ES6 JavaScript کا 2015 والا version ہے جس میں کئی نئی اور آسان features شامل کی گئیں۔"),
            TechWord(97, "Event Loop", 'E', "واقعات کا چکر - JavaScript کا دل", "Event Loop JavaScript کا وہ mechanism ہے جو async operations کو manage کرتا ہے۔"),
            TechWord(98, "Edge Computing", 'E', "کنارہ کمپیوٹنگ - قریب میں processing", "Edge Computing میں data کو cloud بھیجنے کی بجائے source کے قریب ہی process کیا جاتا ہے۔"),
            TechWord(99, "Elasticity", 'E', "لچک - ضرورت کے مطابق پھیلنا", "Elasticity cloud systems کی صلاحیت ہے کہ load بڑھنے پر خود بڑھ جائیں اور کم ہونے پر سکڑ جائیں۔"),
            TechWord(100, "Entity", 'E', "ہستی - database میں اصل چیز", "Entity database میں وہ اصل چیز ہے جس کے بارے میں data رکھا جاتا ہے۔ جیسے Student، Product۔"),

            // ===== F =====
            TechWord(101, "Framework", 'F', "فریم ورک - تیار ڈھانچہ", "Framework ایک تیار ڈھانچہ ہے جس پر application بنائی جاتی ہے۔ React، Angular، Django سب frameworks ہیں۔"),
            TechWord(102, "Function", 'F', "فنکشن - کام کرنے والا بلاک", "Function کوڈ کا وہ حصہ ہے جو ایک خاص کام کرتا ہے اور بار بار استعمال کیا جا سکتا ہے۔"),
            TechWord(103, "Frontend", 'F', "فرنٹ اینڈ - جو صارف دیکھتا ہے", "Frontend وہ حصہ ہے جو صارف اسکرین پر دیکھتا اور استعمال کرتا ہے — buttons، forms، design۔"),
            TechWord(104, "Firewall", 'F', "فائر وال - حفاظتی دیوار", "Firewall ایک حفاظتی نظام ہے جو آنے جانے والی network traffic کو چیک کرتا اور غیر مجاز access روکتا ہے۔"),
            TechWord(105, "Fork", 'F', "فورک - کوڈ کی نقل کرنا", "Fork کسی repository کی اپنی copy بنانا ہے تاکہ آزادانہ تبدیلیاں کی جا سکیں۔"),
            TechWord(106, "Full Stack", 'F', "فل اسٹیک - frontend اور backend دونوں", "Full Stack Developer وہ ہے جو frontend اور backend دونوں کام کر سکتا ہو۔"),
            TechWord(107, "Float", 'F', "فلوٹ - اعشاریہ نمبر", "Float وہ data type ہے جو اعشاریہ نمبر رکھتا ہے جیسے 3.14 یا 2.5۔"),
            TechWord(108, "Fetch", 'F', "فیچ - ڈیٹا لانا", "Fetch API JavaScript کا طریقہ ہے جس سے server سے data لایا جاتا ہے۔"),
            TechWord(109, "File System", 'F', "فائل سسٹم - فائلوں کا نظام", "File System وہ طریقہ ہے جس سے operating system storage پر files منظم کرتا ہے۔"),
            TechWord(110, "Functional Programming", 'F', "فنکشنل پروگرامنگ - فنکشن پر مبنی", "Functional Programming وہ style ہے جس میں pure functions استعمال ہوتے ہیں اور data نہیں بدلا جاتا۔"),
            TechWord(111, "Fibonacci", 'F', "فیبوناچی - مشہور نمبر سیریز", "Fibonacci sequence وہ سیریز ہے جس میں ہر نمبر پچھلے دو کا مجموعہ ہوتا ہے: 1,1,2,3,5,8..."),
            TechWord(112, "Flicker", 'F', "فلکر - اسکرین کا کانپنا", "Flicker وہ مسئلہ ہے جس میں UI بہت تیزی سے update ہوتا ہے اور کانپتا دکھتا ہے۔"),
            TechWord(113, "Flux", 'F', "فلکس - React کا data flow", "Flux React applications میں data flow manage کرنے کا architecture pattern ہے۔"),
            TechWord(114, "Feature Flag", 'F', "فیچر فلیگ - سوئچ سے فیچر on/off", "Feature Flag وہ switch ہے جو کسی feature کو deploy کیے بغیر on یا off کر سکتا ہے۔"),
            TechWord(115, "Fuzzy Search", 'F', "دھندلی تلاش - تقریبی میل", "Fuzzy Search وہ search ہے جو exact match نہ ملنے پر قریبی نتائج بھی دکھاتی ہے۔"),
            TechWord(116, "Foreign Key", 'F', "غیر ملکی کلید - table کا رشتہ", "Foreign Key وہ column ہے جو دو database tables کو آپس میں جوڑتا ہے۔"),
            TechWord(117, "Favicon", 'F', "فیوی کون - ویب سائٹ کا چھوٹا آئیکن", "Favicon وہ چھوٹا icon ہے جو browser tab پر website کے نام کے ساتھ دکھتا ہے۔"),
            TechWord(118, "Failover", 'F', "ناکامی پر منتقلی", "Failover وہ خودکار عمل ہے جس میں ایک system ناکام ہونے پر دوسرا اپنی جگہ لے لیتا ہے۔"),
            TechWord(119, "Factory Pattern", 'F', "فیکٹری پیٹرن - object بنانے کا طریقہ", "Factory Pattern ایک design pattern ہے جس میں objects بنانے کی ذمہ داری ایک خاص class کو دی جاتی ہے۔"),
            TechWord(120, "Fragment", 'F', "ٹکڑا - UI کا چھوٹا حصہ", "Fragment Android میں UI کا وہ حصہ ہے جو Activity کے اندر رہتا ہے اور الگ سے manage ہو سکتا ہے۔"),

            // ===== G =====
            TechWord(121, "Git", 'G', "گٹ - کوڈ کی تاریخ رکھنے کا نظام", "Git ایک version control system ہے جو code کی تمام تبدیلیوں کا ریکارڈ رکھتا ہے۔"),
            TechWord(122, "GUI", 'G', "جی یو آئی - بصری انٹرفیس", "GUI یعنی Graphical User Interface — وہ بصری interface جس میں icons اور buttons ہوتے ہیں بجائے commands کے۔"),
            TechWord(123, "GitHub", 'G', "گٹ ہب - کوڈ رکھنے کی آنلائن جگہ", "GitHub ایک online platform ہے جہاں developers اپنا code رکھتے اور دوسروں کے ساتھ مل کر کام کرتے ہیں۔"),
            TechWord(124, "Global Variable", 'G', "عالمی متغیر - ہر جگہ قابل رسائی", "Global Variable وہ variable ہے جسے program میں کہیں سے بھی access کیا جا سکتا ہے۔"),
            TechWord(125, "Garbage Collection", 'G', "کوڑا اٹھانا - غیر ضروری memory خالی کرنا", "Garbage Collection وہ خودکار عمل ہے جس میں unused memory کو صاف کیا جاتا ہے۔"),
            TechWord(126, "Gateway", 'G', "گیٹ وے - نیٹ ورک کا دروازہ", "Gateway وہ device یا software ہے جو دو مختلف networks کے درمیان رابطے کا کام کرتا ہے۔"),
            TechWord(127, "GraphQL", 'G', "گراف کیو ایل - لچکدار API زبان", "GraphQL ایک query language ہے جس سے API سے صرف مطلوبہ data لیا جا سکتا ہے۔"),
            TechWord(128, "Grid System", 'G', "گرڈ سسٹم - صفحے کی ترتیب", "Grid System ویب ڈیزائن میں صفحے کو columns میں تقسیم کرنے کا نظام ہے۔"),
            TechWord(129, "GDPR", 'G', "جی ڈی پی آر - ڈیٹا تحفظ کا قانون", "GDPR یعنی General Data Protection Regulation — یورپی یونین کا قانون جو لوگوں کے data کی حفاظت کرتا ہے۔"),
            TechWord(130, "Go Language", 'G', "گو زبان - Google کی programming زبان", "Go ایک fast اور simple programming language ہے جو Google نے بنائی۔"),
            TechWord(131, "GPU", 'G', "جی پی یو - گرافکس کا processor", "GPU یعنی Graphics Processing Unit — وہ chip جو graphics اور parallel computing کا کام کرتی ہے۔"),
            TechWord(132, "Graceful Degradation", 'G', "خوبصورت تنزلی - پرانے پر بھی کام", "Graceful Degradation یہ یقینی بنانا ہے کہ پرانے browsers پر بھی basic functionality کام کرے۔"),
            TechWord(133, "Grep", 'G', "گریپ - متن میں تلاش کا ٹول", "Grep Linux command ہے جو files میں مخصوص text ڈھونڈتا ہے۔"),
            TechWord(134, "Git Merge", 'G', "گٹ ملانا - branches جوڑنا", "Git Merge دو branches کو ایک میں ملانے کا عمل ہے۔"),
            TechWord(135, "Git Clone", 'G', "گٹ کلون - repository کاپی کرنا", "Git Clone کسی repository کو اپنے computer پر copy کرنے کا command ہے۔"),
            TechWord(136, "Gradle", 'G', "گریڈل - build automation tool", "Gradle ایک build tool ہے جو Android apps compile کرنے اور dependencies manage کرنے میں مدد دیتا ہے۔"),
            TechWord(137, "Graph", 'G', "گراف - جڑے ہوئے nodes کا ڈھانچہ", "Graph ایک data structure ہے جس میں nodes اور edges ہوتے ہیں۔ Social networks graph structure استعمال کرتے ہیں۔"),
            TechWord(138, "Google Cloud", 'G', "گوگل کلاؤڈ - گوگل کی cloud services", "Google Cloud Platform گوگل کی وہ services ہیں جو cloud computing، storage اور AI فراہم کرتی ہیں۔"),
            TechWord(139, "GIF", 'G', "جف - متحرک تصویر", "GIF ایک image format ہے جس میں animation ہو سکتی ہے۔"),
            TechWord(140, "Geolocation", 'G', "جغرافیائی مقام - device کی جگہ معلوم کرنا", "Geolocation device کے GPS یا network سے اس کا مقام معلوم کرنے کی technology ہے۔"),

            // ===== H =====
            TechWord(141, "HTML", 'H', "ایچ ٹی ایم ایل - ویب صفحے کی زبان", "HTML یعنی HyperText Markup Language — وہ زبان جس میں ویب صفحوں کا ڈھانچہ بنایا جاتا ہے۔"),
            TechWord(142, "HTTP", 'H', "ایچ ٹی ٹی پی - ویب کا پروٹوکول", "HTTP یعنی HyperText Transfer Protocol — انٹرنیٹ پر data بھیجنے اور لینے کا طریقہ۔"),
            TechWord(143, "Hash", 'H', "ہیش - ڈیٹا کا مختصر نشان", "Hash ایک function ہے جو کسی بھی data کو ایک مقررہ لمبائی کے unique code میں بدل دیتا ہے۔"),
            TechWord(144, "Hosting", 'H', "ہوسٹنگ - ویب سائٹ رکھنے کی جگہ", "Hosting وہ سروس ہے جو آپ کی website کو server پر رکھتی ہے تاکہ دنیا بھر سے access ہو سکے۔"),
            TechWord(145, "Hook", 'H', "ہک - React کا خاص function", "Hook React میں وہ functions ہیں جو functional components میں state اور lifecycle features دیتے ہیں۔"),
            TechWord(146, "Heap", 'H', "ہیپ - متحرک memory کی جگہ", "Heap وہ memory area ہے جہاں runtime پر dynamically data رکھا جاتا ہے۔"),
            TechWord(147, "HTTPS", 'H', "ایچ ٹی ٹی پی ایس - محفوظ ویب پروٹوکول", "HTTPS وہ HTTP ہے جس میں encryption شامل ہے۔ آپ کا data محفوظ رہتا ہے۔"),
            TechWord(148, "Hardcoding", 'H', "ہارڈ کوڈنگ - قدر کو سیدھا لکھنا", "Hardcoding کسی قدر کو directly code میں لکھنا ہے بجائے variable استعمال کرنے کے۔ یہ اچھی practice نہیں۔"),
            TechWord(149, "Hotfix", 'H', "ہاٹ فکس - فوری مرمت", "Hotfix production میں موجود critical bug کو فوری ٹھیک کرنا ہے۔"),
            TechWord(150, "High Availability", 'H', "اعلی دستیابی - ہر وقت دستیاب", "High Availability وہ systems ہیں جو 99.99% وقت چلتے رہیں اور کبھی بند نہ ہوں۔"),
            TechWord(151, "Heroku", 'H', "ہیروکو - cloud deployment platform", "Heroku ایک cloud platform ہے جہاں آسانی سے web applications deploy کی جا سکتی ہیں۔"),
            TechWord(152, "HTML5", 'H', "ایچ ٹی ایم ایل پانچ - جدید HTML", "HTML5 HTML کا جدید version ہے جس میں video، audio اور canvas جیسی نئی features ہیں۔"),
            TechWord(153, "Hyperlink", 'H', "ہائپر لنک - ایک صفحے سے دوسرے پر جانا", "Hyperlink وہ link ہے جس پر click کرنے سے کسی اور صفحے یا website پر جایا جا سکتا ہے۔"),
            TechWord(154, "Handler", 'H', "ہینڈلر - واقعات سنبھالنے والا", "Handler وہ function ہے جو کسی event یا request کو handle کرتا ہے۔"),
            TechWord(155, "Header", 'H', "ہیڈر - اضافی معلومات", "HTTP Header request یا response میں اضافی معلومات ہوتی ہیں جیسے content type، authorization۔"),
            TechWord(156, "Hybrid App", 'H', "ہائبرڈ ایپ - ملی جلی ایپ", "Hybrid App وہ mobile app ہے جو web technologies سے بنی ہو لیکن native app کی طرح کام کرے۔"),
            TechWord(157, "HDD", 'H', "ایچ ڈی ڈی - روایتی ہارڈ ڈسک", "HDD یعنی Hard Disk Drive — وہ storage device جس میں گھومتی disk پر data محفوظ ہوتا ہے۔"),
            TechWord(158, "Hot Reload", 'H', "ہاٹ ری لوڈ - تبدیلی فوری دیکھنا", "Hot Reload وہ feature ہے جس میں code بدلنے پر app restart کیے بغیر تبدیلی دکھ جاتی ہے۔"),
            TechWord(159, "Heuristic", 'H', "تجربی قاعدہ - اندازے سے حل", "Heuristic وہ approach ہے جس میں exact solution کی بجائے practical اندازے سے مسئلہ حل کیا جاتا ہے۔"),
            TechWord(160, "Hexadecimal", 'H', "سولہ بنیادی - 16 پر مبنی نمبر", "Hexadecimal وہ number system ہے جس میں 0-9 اور A-F استعمال ہوتے ہیں۔ Colors hex میں لکھے جاتے ہیں۔"),

            // ===== I =====
            TechWord(161, "IDE", 'I', "آئی ڈی ای - کوڈ لکھنے کا ماحول", "IDE یعنی Integrated Development Environment — وہ software جس میں code لکھا، چلایا اور test کیا جاتا ہے۔"),
            TechWord(162, "Inheritance", 'I', "وراثت - خصوصیات کا ملنا", "Inheritance OOP میں وہ صلاحیت ہے جس سے ایک class دوسری class کی properties اور methods لے سکتی ہے۔"),
            TechWord(163, "Instance", 'I', "مثال - class سے بنا object", "Instance class کا وہ object ہے جو memory میں موجود ہو۔"),
            TechWord(164, "Interface", 'I', "انٹرفیس - معاہدہ", "Interface وہ contract ہے جو classes کو implement کرنا پڑتا ہے۔ یہ بتاتا ہے کہ class میں کیا ہونا چاہیے۔"),
            TechWord(165, "IP Address", 'I', "آئی پی ایڈریس - نیٹ ورک کا پتہ", "IP Address ہر device کا وہ unique نمبر ہے جو اسے network پر پہچانتا ہے۔"),
            TechWord(166, "IoT", 'I', "آئی او ٹی - اشیاء کا انٹرنیٹ", "IoT یعنی Internet of Things — عام اشیاء کا انٹرنیٹ سے جڑنا جیسے smart fridge یا smart bulb۔"),
            TechWord(167, "Iteration", 'I', "تکرار - بار بار دہرانا", "Iteration loop میں ایک cycle کو کہتے ہیں۔ ہر بار loop چلنا ایک iteration ہے۔"),
            TechWord(168, "Infrastructure", 'I', "بنیادی ڈھانچہ - سسٹم کی بنیاد", "Infrastructure وہ hardware اور software resources ہیں جن پر applications چلتی ہیں۔"),
            TechWord(169, "Integration", 'I', "انضمام - حصوں کو جوڑنا", "Integration مختلف systems یا components کو ملا کر ایک کام کرنا ہے۔"),
            TechWord(170, "Integer", 'I', "عدد صحیح - بغیر اعشاریہ نمبر", "Integer وہ data type ہے جس میں صرف پورے نمبر ہوتے ہیں جیسے 1، 5، 100۔"),
            TechWord(171, "Interpreter", 'I', "مترجم - کوڈ کا آن دی فلائی ترجمہ", "Interpreter code کو line by line پڑھتا اور چلاتا ہے — compiler کی طرح پہلے سب ترجمہ نہیں کرتا۔"),
            TechWord(172, "Index", 'I', "اشاریہ - تیز تلاش کے لیے نشان", "Database index وہ structure ہے جو data ڈھونڈنے کو تیز بناتا ہے۔"),
            TechWord(173, "Input", 'I', "داخلہ - باہر سے آنے والا", "Input وہ data ہے جو user یا system باہر سے program میں دیتا ہے۔"),
            TechWord(174, "Import", 'I', "درآمد - دوسری جگہ سے code لانا", "Import کسی دوسری file یا library سے code کو اپنے program میں شامل کرنا ہے۔"),
            TechWord(175, "Immutable", 'I', "ناقابل تبدیل - نہ بدلنے والا", "Immutable object وہ ہے جسے بنانے کے بعد تبدیل نہیں کیا جا سکتا۔"),
            TechWord(176, "Incident", 'I', "حادثہ - سسٹم میں مسئلہ", "Incident وہ واقعہ ہے جب کوئی service خراب ہو یا صحیح کام نہ کرے۔"),
            TechWord(177, "IMAP", 'I', "آئی میپ - ای میل پروٹوکول", "IMAP وہ protocol ہے جس سے email server پر رہتی ہے اور کئی devices سے access ہوتی ہے۔"),
            TechWord(178, "IaaS", 'I', "آئی اے اے ایس - بنیادی ڈھانچہ بطور سروس", "IaaS یعنی Infrastructure as a Service — AWS اور Azure cloud پر virtual servers فراہم کرتے ہیں۔"),
            TechWord(179, "Idempotent", 'I', "یکساں نتیجہ - بار بار کرنے سے فرق نہ پڑے", "Idempotent operation وہ ہے جسے ایک یا کئی بار کریں، نتیجہ ایک ہو۔"),
            TechWord(180, "Isolation", 'I', "علیحدگی - ایک کا دوسرے پر اثر نہیں", "Isolation database transactions میں یہ یقینی بنانا ہے کہ ایک transaction دوسرے کو متاثر نہ کرے۔"),

            // ===== J =====
            TechWord(181, "Java", 'J', "جاوا - مشہور programming زبان", "Java ایک widely-used programming language ہے۔ Android apps پہلے صرف Java میں بنتی تھیں۔"),
            TechWord(182, "JavaScript", 'J', "جاوا اسکرپٹ - ویب کی زبان", "JavaScript وہ programming language ہے جو websites کو interactive بناتی ہے۔"),
            TechWord(183, "JSON", 'J', "جے ایس او این - ڈیٹا کا فارمیٹ", "JSON یعنی JavaScript Object Notation — data store کرنے اور بھیجنے کا آسان format۔"),
            TechWord(184, "JVM", 'J', "جے وی ایم - Java کا چلانے کا نظام", "JVM یعنی Java Virtual Machine — وہ software جو Java code کو مختلف systems پر چلاتا ہے۔"),
            TechWord(185, "jQuery", 'J', "جے کیوری - JavaScript library", "jQuery ایک JavaScript library ہے جو DOM manipulation اور AJAX کو آسان بناتی ہے۔"),
            TechWord(186, "JWT", 'J', "جے ڈبلیو ٹی - محفوظ token", "JWT یعنی JSON Web Token — authentication کے لیے استعمال ہونے والا محفوظ token۔"),
            TechWord(187, "Jest", 'J', "جیسٹ - JavaScript testing tool", "Jest ایک popular JavaScript testing framework ہے۔"),
            TechWord(188, "Jenkins", 'J', "جینکنز - CI/CD tool", "Jenkins ایک automation server ہے جو code build اور deploy کرنے کو خودکار بناتا ہے۔"),
            TechWord(189, "Join", 'J', "جوائن - tables کو ملانا", "SQL میں Join دو یا زیادہ tables کے data کو ملا کر دکھاتا ہے۔"),
            TechWord(190, "JSX", 'J', "جے ایس ایکس - React کا HTML", "JSX JavaScript میں HTML جیسا syntax ہے جو React میں UI بنانے کے لیے استعمال ہوتا ہے۔"),
            TechWord(191, "Java EE", 'J', "جاوا ای ای - انٹرپرائز Java", "Java EE یعنی Java Enterprise Edition — بڑے کاروباری applications کے لیے Java کا version۔"),
            TechWord(192, "JDBC", 'J', "جے ڈی بی سی - Java database رابطہ", "JDBC یعنی Java Database Connectivity — Java program کو database سے جوڑنے کا طریقہ۔"),
            TechWord(193, "JSON Schema", 'J', "جے ایس او این اسکیما - ڈیٹا کا خاکہ", "JSON Schema بتاتا ہے کہ JSON data کیسا ہونا چاہیے — کون سے fields ضروری ہیں۔"),
            TechWord(194, "Jira", 'J', "جیرا - project management tool", "Jira ایک project management software ہے جس سے teams اپنے tasks track کرتی ہیں۔"),
            TechWord(195, "Just-In-Time", 'J', "ضرورت پر کمپائل کرنا", "JIT Compilation وہ technique ہے جس میں code کو run ہونے سے پہلے compile کیا جاتا ہے۔"),
            TechWord(196, "Job Queue", 'J', "کام کی قطار - ترتیب سے کام کرنا", "Job Queue میں کام ترتیب سے رکھے جاتے ہیں اور ایک ایک کر کے execute ہوتے ہیں۔"),
            TechWord(197, "JSON API", 'J', "جے ایس او این اے پی آئی", "JSON API ایک specification ہے جو بتاتی ہے کہ JSON استعمال کرنے والی APIs کیسے بنائی جائیں۔"),
            TechWord(198, "JavaFX", 'J', "جاوا ایف ایکس - Java GUI framework", "JavaFX Java میں desktop GUI applications بنانے کا framework ہے۔"),
            TechWord(199, "Jetpack", 'J', "جیٹ پیک - Android libraries", "Android Jetpack Google کی وہ libraries ہیں جو Android development آسان بناتی ہیں۔"),
            TechWord(200, "Jupyter", 'J', "جوپیٹر - interactive notebook", "Jupyter Notebook ایک tool ہے جس میں code لکھ کر فوری چلایا اور نتیجہ دیکھا جا سکتا ہے۔"),

            // ===== K =====
            TechWord(201, "Kotlin", 'K', "کوٹلن - جدید Android زبان", "Kotlin ایک modern programming language ہے جو Android development کے لیے سرکاری زبان ہے۔"),
            TechWord(202, "Kubernetes", 'K', "کوبرنیٹس - container انتظام", "Kubernetes containers کو بڑے پیمانے پر manage کرنے کا system ہے۔"),
            TechWord(203, "Key-Value Store", 'K', "کلید قدر ذخیرہ - آسان database", "Key-Value Store ایک simple database ہے جیسے dictionary جس میں ہر key کی ایک value ہوتی ہے۔"),
            TechWord(204, "Kernel", 'K', "کرنل - OS کا مرکز", "Kernel operating system کا وہ مرکزی حصہ ہے جو hardware اور software کے درمیان رابطہ کرتا ہے۔"),
            TechWord(205, "Kafka", 'K', "کافکا - پیغام رسانی نظام", "Apache Kafka ایک distributed messaging system ہے جو بڑے پیمانے پر real-time data handle کرتا ہے۔"),
            TechWord(206, "Key", 'K', "کلید - شناخت یا رسائی کا ذریعہ", "Key database میں unique identifier ہے۔ Cryptography میں data encrypt/decrypt کرتا ہے۔"),
            TechWord(207, "KPI", 'K', "کے پی آئی - کارکردگی کا پیمانہ", "KPI یعنی Key Performance Indicator — وہ پیمانہ جس سے کامیابی ناپی جاتی ہے۔"),
            TechWord(208, "Knowledge Base", 'K', "علمی مرکز - معلومات کا ذخیرہ", "Knowledge Base وہ online collection ہے جہاں product کے بارے میں مددگار مضامین ہوتے ہیں۔"),
            TechWord(209, "Keystore", 'K', "کی اسٹور - certificate ذخیرہ", "Keystore وہ file ہے جس میں security certificates اور keys محفوظ رہتے ہیں۔"),
            TechWord(210, "K-Nearest Neighbor", 'K', "قریبی پڑوسی - ML algorithm", "KNN ایک machine learning algorithm ہے جو نئے data کو قریبی مثالوں کی بنیاد پر classify کرتا ہے۔"),
            TechWord(211, "Kibana", 'K', "کبانہ - ڈیٹا visualization", "Kibana ایک visualization tool ہے جو Elasticsearch کے data کو graphs میں دکھاتا ہے۔"),
            TechWord(212, "Kotlin Coroutines", 'K', "کوٹلن کوروٹائنز - async programming", "Kotlin Coroutines وہ feature ہے جو async code کو synchronous جیسا لکھنے دیتا ہے۔"),
            TechWord(213, "KVM", 'K', "کے وی ایم - virtualization", "KVM یعنی Kernel-based Virtual Machine — Linux میں virtual machines چلانے کی technology۔"),
            TechWord(214, "KISS Principle", 'K', "سادہ رکھو - پیچیدہ نہ بنائو", "KISS یعنی Keep It Simple Stupid — code اور design کو سادہ رکھنے کا اصول۔"),
            TechWord(215, "Keystroke", 'K', "کی اسٹروک - keyboard کا ایک دبانا", "Keystroke keyboard پر ایک key دبانے کا عمل ہے۔"),
            TechWord(216, "Kiosk Mode", 'K', "کیوسک موڈ - ایک ہی ایپ تک محدود", "Kiosk Mode وہ setting ہے جس میں device صرف ایک app چلاتا ہے جیسے ATM۔"),
            TechWord(217, "K8s", 'K', "کے ایٹ ایس - Kubernetes کا مختصر نام", "K8s Kubernetes کا مختصر نام ہے — K اور s کے درمیان 8 حروف ہیں۔"),
            TechWord(218, "Kotlin Flow", 'K', "کوٹلن فلو - data stream", "Kotlin Flow ایک reactive streams API ہے جو async data کو stream کے طور پر handle کرتی ہے۔"),
            TechWord(219, "Key Binding", 'K', "کی بائنڈنگ - shortcut key", "Key Binding keyboard shortcut کو کسی action سے جوڑنا ہے۔"),
            TechWord(220, "Knowledge Graph", 'K', "علمی گراف - جڑی ہوئی معلومات", "Knowledge Graph ایک network ہے جو entities اور ان کے درمیان تعلق کو دکھاتا ہے۔ Google اسے استعمال کرتا ہے۔"),

            // ===== L =====
            TechWord(221, "Library", 'L', "لائبریری - تیار کوڈ کا مجموعہ", "Library تیار کوڈ کا مجموعہ ہے جسے آپ اپنے program میں استعمال کر سکتے ہیں۔"),
            TechWord(222, "Loop", 'L', "لوپ - بار بار کام کرنا", "Loop وہ code ہے جو بار بار چلتا ہے جب تک کوئی شرط پوری نہ ہو۔"),
            TechWord(223, "Linux", 'L', "لینکس - open source OS", "Linux ایک free اور open source operating system ہے جو servers پر بہت مقبول ہے۔"),
            TechWord(224, "Load Balancer", 'L', "بوجھ تقسیم کنندہ", "Load Balancer آنے والی requests کو کئی servers میں تقسیم کرتا ہے تاکہ کوئی server زیادہ load سے نہ ٹوٹے۔"),
            TechWord(225, "Latency", 'L', "تاخیر - response آنے میں وقت", "Latency وہ وقت ہے جو request بھیجنے سے response ملنے تک لگتا ہے۔"),
            TechWord(226, "Lambda", 'L', "لیمبڈا - چھوٹا فنکشن", "Lambda ایک anonymous function ہے جسے variable میں رکھا اور بھیجا جا سکتا ہے۔"),
            TechWord(227, "Legacy Code", 'L', "پرانا کوڈ - پرانا نظام", "Legacy Code پرانا code ہے جو اب بھی کام کر رہا ہے لیکن update کرنا مشکل ہے۔"),
            TechWord(228, "Linked List", 'L', "جڑی فہرست - nodes کی زنجیر", "Linked List ایک data structure ہے جس میں ہر element اگلے کی طرف اشارہ کرتا ہے۔"),
            TechWord(229, "Log", 'L', "لاگ - واقعات کا ریکارڈ", "Log وہ file ہے جس میں system کے واقعات ریکارڈ ہوتے ہیں — debugging میں بہت مدد آتا ہے۔"),
            TechWord(230, "LGTM", 'L', "ایل جی ٹی ایم - مجھے ٹھیک لگتا ہے", "LGTM یعنی Looks Good To Me — code review میں approval دینے کا مختصر طریقہ۔"),
            TechWord(231, "Lazy Loading", 'L', "سست لوڈنگ - ضرورت پر لوڈ کرنا", "Lazy Loading میں چیزیں ضرورت پڑنے پر load ہوتی ہیں، شروع میں نہیں — performance بہتر ہوتی ہے۔"),
            TechWord(232, "LDAP", 'L', "ایل ڈی اے پی - directory access", "LDAP یعنی Lightweight Directory Access Protocol — users کو directory سے authenticate کرنا۔"),
            TechWord(233, "Lifecycle", 'L', "زندگی کا چکر - component کا سفر", "Lifecycle component کے شروع سے آخر تک کے مراحل ہیں — جیسے Android Activity کا lifecycle۔"),
            TechWord(234, "Linter", 'L', "لنٹر - کوڈ کا نگران", "Linter وہ tool ہے جو code میں style اور syntax غلطیاں خودکار ڈھونڈتا ہے۔"),
            TechWord(235, "Lock", 'L', "قفل - resource کو محفوظ رکھنا", "Lock وہ mechanism ہے جو resource کو ایک وقت میں صرف ایک process کو دیتا ہے۔"),
            TechWord(236, "LAN", 'L', "لین - مقامی نیٹ ورک", "LAN یعنی Local Area Network — ایک عمارت یا چھوٹے علاقے میں computers کا network۔"),
            TechWord(237, "Layout", 'L', "لے آؤٹ - UI کی ترتیب", "Layout UI میں elements کو arrange کرنے کا طریقہ ہے۔"),
            TechWord(238, "Live Data", 'L', "لائیو ڈیٹا - مشاہدہ کے قابل ڈیٹا", "LiveData Android کا وہ data holder ہے جو UI کو خودکار update کرتا ہے جب data بدلے۔"),
            TechWord(239, "Load Testing", 'L', "بوجھ آزمائش", "Load Testing یہ جانچنا ہے کہ system بہت زیادہ users کا بوجھ سہہ سکتا ہے یا نہیں۔"),
            TechWord(240, "Local Variable", 'L', "مقامی متغیر - محدود رسائی", "Local Variable صرف اس function یا block میں accessible ہے جس میں بنایا گیا ہو۔"),

            // ===== M =====
            TechWord(241, "Machine Learning", 'M', "مشین لرننگ - سیکھنے والی مشین", "Machine Learning AI کی وہ شاخ ہے جس میں computers data سے خود سیکھتے ہیں بغیر explicitly program کیے۔"),
            TechWord(242, "Microservices", 'M', "مائیکرو سروسز - چھوٹی سروسز", "Microservices architecture میں application کو چھوٹے، آزاد services میں تقسیم کیا جاتا ہے۔"),
            TechWord(243, "Middleware", 'M', "درمیانی سافٹ ویئر", "Middleware وہ software ہے جو مختلف applications یا layers کے درمیان رابطے کا کام کرتا ہے۔"),
            TechWord(244, "MongoDB", 'M', "مانگو ڈی بی - NoSQL database", "MongoDB ایک NoSQL database ہے جو data کو JSON جیسے documents میں store کرتا ہے۔"),
            TechWord(245, "MVP", 'M', "ایم وی پی - کم سے کم قابل مصنوع", "MVP یعنی Minimum Viable Product — product کا وہ ابتدائی version جس میں صرف ضروری features ہوں۔"),
            TechWord(246, "Memory Leak", 'M', "میموری رساو - غیر ضروری memory رہنا", "Memory Leak وہ bug ہے جس میں program memory استعمال کرتا ہے لیکن جب کام ختم ہو تو واپس نہیں کرتا۔"),
            TechWord(247, "Merge", 'M', "ملانا - branches کو جوڑنا", "Merge Git میں دو branches کو ملانے کا عمل ہے۔"),
            TechWord(248, "Mock", 'M', "نقلی - testing کے لیے جعلی object", "Mock testing میں real object کی جگہ وہ fake object استعمال ہوتا ہے جو مخصوص جواب دیتا ہے۔"),
            TechWord(249, "Module", 'M', "ماڈیول - کوڈ کا آزاد حصہ", "Module code کا وہ آزاد حصہ ہے جسے import اور export کیا جا سکے۔"),
            TechWord(250, "MVC", 'M', "ایم وی سی - تین حصوں کا ڈھانچہ", "MVC یعنی Model View Controller — application کو تین حصوں میں تقسیم کرنے کا pattern۔"),
            TechWord(251, "MySQL", 'M', "مائی ایس کیو ایل - مشہور database", "MySQL ایک popular relational database management system ہے۔"),
            TechWord(252, "Manifest", 'M', "منشور - app کی معلومات کی فائل", "Manifest file Android کو app کے بارے میں ضروری معلومات دیتی ہے۔"),
            TechWord(253, "Multithreading", 'M', "کثیر دھاگہ - ایک ساتھ کئی کام", "Multithreading ایک program میں ایک ساتھ کئی threads چلانا ہے۔"),
            TechWord(254, "Message Queue", 'M', "پیغامات کی قطار", "Message Queue میں messages ترتیب سے رکھے جاتے ہیں اور systems انہیں آہستہ آہستہ process کرتے ہیں۔"),
            TechWord(255, "Monitoring", 'M', "نگرانی - سسٹم کو دیکھتے رہنا", "Monitoring system کی health اور performance کو مسلسل چیک کرنا ہے۔"),
            TechWord(256, "Mobile First", 'M', "موبائل پہلے - موبائل کے لیے ڈیزائن", "Mobile First approach میں پہلے چھوٹی اسکرین کے لیے design کیا جاتا ہے پھر بڑی کے لیے۔"),
            TechWord(257, "Mutation", 'M', "تبدیلی - data بدلنا", "Mutation کسی object یا variable کی value کو directly بدلنا ہے۔ Functional programming میں اجتناب کیا جاتا ہے۔"),
            TechWord(258, "Multiprocessing", 'M', "متعدد پروسیسنگ", "Multiprocessing میں کئی processors ایک ساتھ کام کرتے ہیں۔"),
            TechWord(259, "Migration", 'M', "منتقلی - database یا code کی نقل مکانی", "Migration database structure یا data کو ایک format سے دوسرے میں منتقل کرنا ہے۔"),
            TechWord(260, "Memoization", 'M', "یادداشت - نتائج محفوظ رکھنا", "Memoization وہ optimization ہے جس میں function کے نتائج cache میں رکھے جاتے ہیں تاکہ دوبارہ calculate نہ ہوں۔"),

            // ===== N =====
            TechWord(261, "Node.js", 'N', "نوڈ جے ایس - server side JavaScript", "Node.js JavaScript کو browser سے باہر server پر چلاتا ہے۔"),
            TechWord(262, "Null", 'N', "نل - کوئی قدر نہیں", "Null کا مطلب ہے کوئی قدر موجود نہیں۔ یہ بتاتا ہے کہ variable خالی ہے۔"),
            TechWord(263, "Network", 'N', "نیٹ ورک - جڑے ہوئے devices", "Network آپس میں جڑے computers اور devices کا مجموعہ ہے جو data share کر سکتے ہیں۔"),
            TechWord(264, "NoSQL", 'N', "نو ایس کیو ایل - غیر روایتی database", "NoSQL database وہ ہے جو traditional table format استعمال نہیں کرتا۔ زیادہ لچکدار ہوتا ہے۔"),
            TechWord(265, "NPM", 'N', "این پی ایم - Node packages manager", "NPM یعنی Node Package Manager — JavaScript packages install اور manage کرنے کا tool۔"),
            TechWord(266, "Native App", 'N', "مقامی ایپ - OS کے لیے خاص", "Native App وہ ہے جو مخصوص OS کے لیے بنی ہو جیسے Android کے لیے Kotlin یا iOS کے لیے Swift۔"),
            TechWord(267, "Namespace", 'N', "نام کی جگہ - نام کا دائرہ", "Namespace identifiers کا وہ دائرہ ہے جس میں نام unique ہوتے ہیں۔ Naming conflicts سے بچاتا ہے۔"),
            TechWord(268, "Neural Network", 'N', "عصبی نیٹ ورک - دماغ جیسا AI", "Neural Network انسانی دماغ سے متاثر AI model ہے جو layers میں connected nodes سے بنا ہوتا ہے۔"),
            TechWord(269, "Normalization", 'N', "معمول بندی - database ترتیب", "Normalization database design کا عمل ہے جس میں data redundancy ختم کی جاتی ہے۔"),
            TechWord(270, "Notification", 'N', "اطلاع - app کا پیغام", "Notification وہ پیغام ہے جو app آپ کو دیتی ہے جب آپ app نہیں استعمال کر رہے۔"),
            TechWord(271, "NFC", 'N', "این ایف سی - قریبی بے تار رابطہ", "NFC یعنی Near Field Communication — بہت قریب devices کے درمیان wireless communication۔"),
            TechWord(272, "Nginx", 'N', "این جینکس - ویب سرور", "Nginx ایک popular web server ہے جو load balancing بھی کر سکتا ہے۔"),
            TechWord(273, "NLP", 'N', "این ایل پی - قدرتی زبان کی سمجھ", "NLP یعنی Natural Language Processing — AI کی وہ شاخ جو انسانی زبان سمجھتی ہے۔"),
            TechWord(274, "Nonce", 'N', "نونس - ایک بار استعمال نمبر", "Nonce ایک random number ہے جو security کے لیے ایک بار استعمال ہوتا ہے۔"),
            TechWord(275, "Non-blocking", 'N', "غیر روکنے والا", "Non-blocking code وہ ہے جو کسی کام کے ختم ہونے کا انتظار کیے بغیر آگے بڑھ جائے۔"),
            TechWord(276, "Nesting", 'N', "گھونسلہ - ایک کے اندر ایک", "Nesting ایک element کے اندر دوسرے element رکھنا ہے۔ جیسے loops کے اندر loops۔"),
            TechWord(277, "Nibble", 'N', "نبل - 4 bits", "Nibble 4 bits کا مجموعہ ہے — ایک byte کا آدھا حصہ۔"),
            TechWord(278, "Node", 'N', "نوڈ - ڈھانچے کا ایک نقطہ", "Node data structure یا network میں ایک واحد point ہے۔ Linked list اور tree میں nodes ہوتے ہیں۔"),
            TechWord(279, "NTFS", 'N', "این ٹی ایف ایس - Windows فائل سسٹم", "NTFS یعنی New Technology File System — Windows کا وہ file system جو security اور large files support کرتا ہے۔"),
            TechWord(280, "Numeric", 'N', "عددی - نمبروں سے متعلق", "Numeric وہ data ہے جو نمبروں پر مشتمل ہو جیسے integer یا float۔"),

            // ===== O =====
            TechWord(281, "Object", 'O', "آبجیکٹ - کلاس سے بنا نمونہ", "Object OOP میں class کا instance ہے جس میں properties اور methods ہوتے ہیں۔"),
            TechWord(282, "OOP", 'O', "او او پی - آبجیکٹ پر مبنی پروگرامنگ", "OOP یعنی Object Oriented Programming — programming paradigm جس میں objects مرکزی کردار ادا کرتے ہیں۔"),
            TechWord(283, "Open Source", 'O', "اوپن سورس - سب کے لیے کھلا کوڈ", "Open Source وہ software ہے جس کا code سب کے لیے دستیاب ہو اور کوئی بھی استعمال یا تبدیل کر سکے۔"),
            TechWord(284, "Operator", 'O', "آپریٹر - عمل کرنے والا نشان", "Operator وہ symbol ہے جو operation کرتا ہے جیسے + جوڑنے کے لیے، == برابری چیک کے لیے۔"),
            TechWord(285, "Optimization", 'O', "بہتری - بہتر بنانا", "Optimization code یا system کو زیادہ تیز یا کم resources میں کام کرنے کے قابل بنانا ہے۔"),
            TechWord(286, "OAuth", 'O', "او آتھ - تیسری پارٹی لاگ ان", "OAuth وہ protocol ہے جس سے آپ Google یا Facebook account سے دوسری websites پر login کرتے ہیں۔"),
            TechWord(287, "ORM", 'O', "او آر ایم - object اور database کا رابطہ", "ORM یعنی Object Relational Mapping — database کو objects کے ذریعے استعمال کرنا۔"),
            TechWord(288, "Operating System", 'O', "آپریٹنگ سسٹم - بنیادی سافٹ ویئر", "Operating System وہ بنیادی software ہے جو hardware کو manage کرتا ہے جیسے Windows، Linux، Android۔"),
            TechWord(289, "Output", 'O', "خروجی - باہر آنے والا نتیجہ", "Output وہ نتیجہ ہے جو program produce کرتا ہے — screen پر، file میں یا network پر۔"),
            TechWord(290, "Overloading", 'O', "اوور لوڈنگ - ایک نام کئی کام", "Overloading ایک ہی نام کے کئی functions بنانا ہے جن کے parameters مختلف ہوں۔"),
            TechWord(291, "Overriding", 'O', "اوور رائیڈنگ - parent کا طریقہ بدلنا", "Overriding child class میں parent class کے method کو نئے طریقے سے لکھنا ہے۔"),
            TechWord(292, "Offline First", 'O', "آف لائن پہلے - بغیر انٹرنیٹ بھی کام", "Offline First apps وہ ہیں جو internet نہ ہونے پر بھی کام کریں۔"),
            TechWord(293, "On-premise", 'O', "اپنی جگہ پر - خود کا سرور", "On-premise وہ software ہے جو cloud کی بجائے اپنے servers پر چلتا ہے۔"),
            TechWord(294, "Orchestration", 'O', "ترتیب بندی - services کو منظم کرنا", "Orchestration کئی microservices کو خودکار طریقے سے manage کرنا ہے۔"),
            TechWord(295, "Object Pool", 'O', "آبجیکٹ تالاب - دوبارہ استعمال", "Object Pool design pattern ہے جس میں objects بار بار بنانے کی بجائے دوبارہ استعمال کیے جاتے ہیں۔"),
            TechWord(296, "Obfuscation", 'O', "دھندلانا - کوڈ چھپانا", "Obfuscation code کو پڑھنا مشکل بنانا ہے تاکہ reverse engineering نہ ہو سکے۔"),
            TechWord(297, "OpenAPI", 'O', "اوپن اے پی آئی - API کی وضاحت", "OpenAPI specification API کو document کرنے کا standard ہے۔ Swagger اسی پر مبنی ہے۔"),
            TechWord(298, "Object Detection", 'O', "آبجیکٹ شناخت - تصاویر میں چیز پہچاننا", "Object Detection AI کی وہ صلاحیت ہے جس سے تصویر یا video میں اشیاء پہچانی جاتی ہیں۔"),
            TechWord(299, "OLAP", 'O', "او ایل اے پی - تجزیاتی queries", "OLAP یعنی Online Analytical Processing — بڑے data کا تجزیہ کرنے کے لیے optimized database operations۔"),
            TechWord(300, "Observable", 'O', "مشاہدہ پذیر - تبدیلی دیکھنے والا", "Observable ایک pattern ہے جس میں data stream کو subscribe کیا جاتا ہے اور تبدیلی پر خودکار update ملتا ہے۔"),

            // ===== P =====
            TechWord(301, "Prototype", 'P', "پروٹوٹائپ - ابتدائی نمونہ", "Prototype کسی product کا ابتدائی نمونہ ہے جو test کے لیے بنایا جاتا ہے۔"),
            TechWord(302, "Python", 'P', "پائتھن - آسان programming زبان", "Python ایک simple اور popular programming language ہے جو AI، Data Science اور automation میں استعمال ہوتی ہے۔"),
            TechWord(303, "Pull Request", 'P', "پل ریکوئیسٹ - code ملانے کی درخواست", "Pull Request Git میں وہ درخواست ہے جس میں developer چاہتا ہے کہ اس کا code main branch میں شامل ہو۔"),
            TechWord(304, "Pipeline", 'P', "پائپ لائن - خودکار عمل کی ترتیب", "Pipeline وہ automated steps ہیں جو code push کرنے پر خودکار چلتے ہیں جیسے build، test، deploy۔"),
            TechWord(305, "Polymorphism", 'P', "کثیر الشکلی - ایک نام کئی شکلیں", "Polymorphism OOP میں ایک interface کا کئی طرح استعمال ہونا ہے۔"),
            TechWord(306, "PostgreSQL", 'P', "پوسٹ گریس کیو ایل - advanced database", "PostgreSQL ایک powerful open source relational database ہے۔"),
            TechWord(307, "Package", 'P', "پیکج - کوڈ کا گروپ", "Package related classes اور files کا مجموعہ ہے جو ایک کام کرتے ہیں۔"),
            TechWord(308, "Parameter", 'P', "پیرامیٹر - فنکشن کو ملنے والی قدر", "Parameter وہ variable ہے جو function کو call کرتے وقت بھیجا جاتا ہے۔"),
            TechWord(309, "Payload", 'P', "بوجھ - اصل ڈیٹا", "Payload request یا response کا وہ اصل data ہے جو کام کا ہو — headers نہیں۔"),
            TechWord(310, "Process", 'P', "عمل - چلتا ہوا پروگرام", "Process ایک چلتا ہوا program ہے جس کی اپنی memory اور resources ہیں۔"),
            TechWord(311, "Protocol", 'P', "پروٹوکول - رابطے کے قواعد", "Protocol وہ rules ہیں جن کے مطابق devices آپس میں communicate کرتے ہیں۔"),
            TechWord(312, "Proxy", 'P', "وکیل - درمیانی سرور", "Proxy server وہ درمیانی server ہے جو client اور main server کے درمیان ہوتا ہے۔"),
            TechWord(313, "Push Notification", 'P', "پش اطلاع - server سے پیغام", "Push Notification وہ message ہے جو server آپ کے device پر بھیجتا ہے۔"),
            TechWord(314, "Primary Key", 'P', "بنیادی کلید - unique پہچان", "Primary Key database table کا وہ column ہے جو ہر row کو uniquely پہچانتا ہے۔"),
            TechWord(315, "Parsing", 'P', "تجزیہ - ڈیٹا کو سمجھنا", "Parsing data کو پڑھ کر structured format میں تبدیل کرنا ہے۔"),
            TechWord(316, "Plugin", 'P', "پلگ ان - اضافی صلاحیت", "Plugin وہ component ہے جو existing software میں نئی functionality شامل کرتا ہے۔"),
            TechWord(317, "Pointer", 'P', "اشارہ - memory address", "Pointer ایک variable ہے جو memory address store کرتا ہے۔ C/C++ میں بہت استعمال ہوتا ہے۔"),
            TechWord(318, "Profiling", 'P', "پروفائلنگ - performance ناپنا", "Profiling program کی performance analyze کرنا ہے تاکہ slow parts ڈھونڈے جا سکیں۔"),
            TechWord(319, "PWA", 'P', "پی ڈبلیو اے - progressive web app", "PWA وہ web app ہے جو native app کی طرح کام کرے — offline بھی چلے، notifications بھی دے۔"),
            TechWord(320, "Pub/Sub", 'P', "اشاعت/اشتراک - messaging pattern", "Pub/Sub ایک messaging pattern ہے جس میں publishers messages بھیجتے ہیں اور subscribers انہیں receive کرتے ہیں۔"),

            // ===== Q =====
            TechWord(321, "Query", 'Q', "سوال - database سے ڈیٹا مانگنا", "Query database سے data مانگنے کا سوال ہے جو SQL زبان میں لکھا جاتا ہے۔"),
            TechWord(322, "Queue", 'Q', "قطار - پہلے آنا پہلے جانا", "Queue وہ data structure ہے جس میں پہلا element سب سے پہلے نکلتا ہے — FIFO۔"),
            TechWord(323, "Quick Sort", 'Q', "فوری ترتیب - تیز sorting algorithm", "Quick Sort ایک fast sorting algorithm ہے جو divide and conquer strategy استعمال کرتا ہے۔"),
            TechWord(324, "QA", 'Q', "کیو اے - معیار کی یقین دہانی", "QA یعنی Quality Assurance — software کی جانچ کرنا کہ یہ درست کام کرتا ہے۔"),
            TechWord(325, "Query Optimization", 'Q', "سوال کی بہتری - database کی رفتار بڑھانا", "Query Optimization database queries کو تیز بنانے کا عمل ہے۔"),
            TechWord(326, "Queue Manager", 'Q', "قطار منتظم - messages کا نگران", "Queue Manager وہ system ہے جو message queue کو manage کرتا ہے۔"),
            TechWord(327, "Qt Framework", 'Q', "کیوٹ فریم ورک - cross platform GUI", "Qt ایک framework ہے جس سے cross-platform GUI applications بنائی جا سکتی ہیں۔"),
            TechWord(328, "Query Builder", 'Q', "سوال بنانے والا", "Query Builder وہ tool ہے جو بغیر SQL لکھے programmatically queries بنانے دیتا ہے۔"),
            TechWord(329, "Quantization", 'Q', "مقداریت - ML model چھوٹا کرنا", "Quantization ML model کو چھوٹا اور تیز بنانے کی technique ہے۔"),
            TechWord(330, "QUIC Protocol", 'Q', "کوئک پروٹوکول - تیز web transport", "QUIC Google کا protocol ہے جو HTTP/3 میں استعمال ہوتا ہے اور HTTPS سے تیز ہے۔"),
            TechWord(331, "Query String", 'Q', "سوال کی تار - URL کا حصہ", "Query String URL میں ? کے بعد کا حصہ ہے جیسے ?name=Ali&age=25۔"),
            TechWord(332, "Quorum", 'Q', "کورم - کم از کم اتفاق", "Quorum distributed systems میں کسی فیصلے کے لیے ضروری کم از کم votes ہیں۔"),
            TechWord(333, "Quaternion", 'Q', "کواٹرنیئن - 3D گردش کا حساب", "Quaternion 3D graphics میں rotation calculate کرنے کا mathematical method ہے۔"),
            TechWord(334, "Query Cache", 'Q', "سوال کا خزانہ - نتائج محفوظ رکھنا", "Query Cache database میں query کے نتائج محفوظ رکھتا ہے تاکہ دوبارہ calculate نہ ہوں۔"),
            TechWord(335, "Quirks Mode", 'Q', "عجیب موڈ - پرانے browser کی نقل", "Quirks Mode وہ browser mode ہے جس میں پرانے web standards کے مطابق page render ہوتا ہے۔"),
            TechWord(336, "Queue Theory", 'Q', "قطار کی نظریہ", "Queue Theory mathematics کی وہ شاخ ہے جو queues اور waiting systems کا مطالعہ کرتی ہے۔"),
            TechWord(337, "Quota", 'Q', "حد - استعمال کی سیمت", "Quota وہ حد ہے جو بتاتی ہے کہ کوئی resource کتنا استعمال ہو سکتا ہے۔"),
            TechWord(338, "Quality Metrics", 'Q', "معیار کا پیمانہ", "Quality Metrics وہ پیمانے ہیں جن سے software کا معیار ناپا جاتا ہے۔"),
            TechWord(339, "Queuing System", 'Q', "قطار نظام - کاموں کا انتظام", "Queuing System وہ نظام ہے جو کاموں کو queue میں رکھ کر ترتیب سے execute کرتا ہے۔"),
            TechWord(340, "Quantum Computing", 'Q', "کوانٹم کمپیوٹنگ - مستقبل کی کمپیوٹنگ", "Quantum Computing quantum mechanics استعمال کر کے بہت پیچیدہ حسابات کرتا ہے۔"),

            // ===== R =====
            TechWord(341, "REST API", 'R', "ریسٹ اے پی آئی - ویب سروس کا معیار", "REST API ایک popular web service design ہے جس میں HTTP methods استعمال ہوتے ہیں۔"),
            TechWord(342, "React", 'R', "ری ایکٹ - UI بنانے کا framework", "React Facebook کا JavaScript framework ہے جو interactive UIs بنانے کے لیے استعمال ہوتا ہے۔"),
            TechWord(343, "Recursion", 'R', "تکرار - خود کو بلانا", "Recursion وہ technique ہے جس میں function خود کو call کرتا ہے جب تک کوئی base case نہ ہو۔"),
            TechWord(344, "Repository", 'R', "ذخیرہ - کوڈ کا گھر", "Repository وہ جگہ ہے جہاں project کا کوڈ اور history محفوظ ہوتی ہے۔"),
            TechWord(345, "Refactoring", 'R', "دوبارہ ترتیب - کوڈ کو بہتر بنانا", "Refactoring کوڈ کی functionality بدلے بغیر اس کی ساخت کو بہتر بنانا ہے۔"),
            TechWord(346, "RAM", 'R', "ریم - عارضی میموری", "RAM یعنی Random Access Memory — چلتے programs کا data عارضی طور پر یہاں رہتا ہے۔"),
            TechWord(347, "Regex", 'R', "ریجیکس - pattern ڈھونڈنا", "Regex یعنی Regular Expression — text میں patterns ڈھونڈنے کا powerful طریقہ۔"),
            TechWord(348, "Rendering", 'R', "پیش کاری - UI بنانا", "Rendering وہ عمل ہے جس میں code سے UI بنائی جاتی ہے اور screen پر دکھائی جاتی ہے۔"),
            TechWord(349, "Rollback", 'R', "واپسی - پرانی حالت میں جانا", "Rollback وہ عمل ہے جس میں کوئی مسئلہ ہونے پر system کو پچھلی حالت میں لایا جاتا ہے۔"),
            TechWord(350, "Runtime", 'R', "رن ٹائم - چلنے کا وقت", "Runtime وہ وقت ہے جب program چل رہا ہو۔ Runtime error وہ ہے جو چلنے کے دوران آئے۔"),
            TechWord(351, "Router", 'R', "روٹر - راستہ دکھانے والا", "Router یا تو network device ہے یا code جو requests کو صحیح جگہ بھیجتا ہے۔"),
            TechWord(352, "Redis", 'R', "ریڈس - تیز in-memory database", "Redis ایک fast in-memory database ہے جو caching اور session storage میں استعمال ہوتا ہے۔"),
            TechWord(353, "Responsive Design", 'R', "جوابدہ ڈیزائن - ہر screen پر ٹھیک", "Responsive Design وہ ہے جس میں website ہر screen size پر خودکار adjust ہو۔"),
            TechWord(354, "Race Condition", 'R', "دوڑ کی حالت - ترتیب کا مسئلہ", "Race Condition وہ bug ہے جو تب آتا ہے جب دو threads ایک ہی resource کو بیک وقت بدلنے کی کوشش کریں۔"),
            TechWord(355, "Read Me", 'R', "ریڈ می - project کی معلومات", "README file وہ پہلی file ہے جو project کے بارے میں بنیادی معلومات دیتی ہے۔"),
            TechWord(356, "Release", 'R', "اجراء - نیا version نکالنا", "Release software کا نیا version عام صارفین کے لیے نکالنا ہے۔"),
            TechWord(357, "Replication", 'R', "نقل - data کی copies", "Replication data کو کئی servers پر copy رکھنا ہے تاکہ کوئی ایک بند ہو تو بھی کام چلے۔"),
            TechWord(358, "Root Access", 'R', "جڑ رسائی - سب سے زیادہ اختیار", "Root Access Linux میں سب سے زیادہ اختیارات کی حالت ہے جس میں سب کچھ کیا جا سکتا ہے۔"),
            TechWord(359, "RPC", 'R', "آر پی سی - دوسرے server کو call", "RPC یعنی Remote Procedure Call — ایک system سے دوسرے system پر function call کرنا۔"),
            TechWord(360, "RAID", 'R', "ریڈ - محفوظ ڈسک سسٹم", "RAID وہ storage system ہے جس میں کئی hard drives مل کر data کو محفوظ رکھتے ہیں۔"),

            // ===== S =====
            TechWord(361, "SQL", 'S', "ایس کیو ایل - database کی زبان", "SQL یعنی Structured Query Language — relational databases سے data manage کرنے کی زبان۔"),
            TechWord(362, "Stack", 'S', "اسٹیک - آخری آنا پہلے جانا", "Stack وہ data structure ہے جس میں آخری آنے والا پہلے نکلتا ہے — LIFO۔"),
            TechWord(363, "Server", 'S', "سرور - خدمت دینے والا کمپیوٹر", "Server وہ کمپیوٹر ہے جو دوسروں کو services فراہم کرتا ہے۔"),
            TechWord(364, "SDK", 'S', "ایس ڈی کے - ڈویلپمنٹ کا ٹول کٹ", "SDK یعنی Software Development Kit — apps بنانے کے لیے tools اور libraries کا مجموعہ۔"),
            TechWord(365, "Scrum", 'S', "اسکرم - Agile framework", "Scrum ایک Agile framework ہے جس میں کام sprints میں ہوتا ہے اور روزانہ standup meeting ہوتی ہے۔"),
            TechWord(366, "Singleton", 'S', "واحد - صرف ایک instance", "Singleton design pattern میں class کا صرف ایک instance ہوتا ہے۔"),
            TechWord(367, "SSH", 'S', "ایس ایس ایچ - محفوظ ریموٹ رسائی", "SSH یعنی Secure Shell — encrypted connection سے remote server استعمال کرنا۔"),
            TechWord(368, "String", 'S', "تار - متن کا ڈیٹا", "String text کا data type ہے۔ حروف کی ترتیب جیسے 'Hello World'۔"),
            TechWord(369, "Swagger", 'S', "سواگر - API دستاویز ٹول", "Swagger ایک tool ہے جو API کو خودکار document کرتا ہے اور test کرنے دیتا ہے۔"),
            TechWord(370, "Syntax", 'S', "نحو - زبان کے قواعد", "Syntax programming language کے وہ قواعد ہیں جن کے مطابق code لکھنا پڑتا ہے۔"),
            TechWord(371, "State", 'S', "حالت - موجودہ data", "State component یا application کا موجودہ data ہے جو UI کو متاثر کرتا ہے۔"),
            TechWord(372, "Subquery", 'S', "ذیلی سوال - سوال کے اندر سوال", "Subquery SQL میں ایک query کے اندر دوسری query ہے۔"),
            TechWord(373, "Scalability", 'S', "توسیع پذیری - بڑھنے کی صلاحیت", "Scalability system کی وہ صلاحیت ہے کہ زیادہ load پر بھی کام کرے۔"),
            TechWord(374, "Sprint", 'S', "اسپرنٹ - مقررہ وقت کا کام", "Sprint Scrum میں کام کا مقررہ وقت ہے — عموماً 2 ہفتے۔"),
            TechWord(375, "Socket", 'S', "ساکٹ - دو طرفہ رابطہ", "Socket دو programs کے درمیان دو طرفہ communication کا endpoint ہے۔"),
            TechWord(376, "Stub", 'S', "اسٹب - testing کا جعلی جواب", "Stub testing میں وہ fake object ہے جو مقررہ جواب دیتا ہے۔"),
            TechWord(377, "SVN", 'S', "ایس وی این - version control", "SVN یعنی Subversion — Git سے پرانا version control system۔"),
            TechWord(378, "SaaS", 'S', "ساس - سافٹ ویئر بطور سروس", "SaaS یعنی Software as a Service — browser سے استعمال ہونے والا software جیسے Gmail۔"),
            TechWord(379, "Serialization", 'S', "سلسلہ بندی - object کو data میں بدلنا", "Serialization object کو ایسی شکل میں بدلنا ہے جسے store یا transmit کیا جا سکے۔"),
            TechWord(380, "Session", 'S', "سیشن - وقتی رابطہ", "Session user کے login سے logout تک کا وقتی رابطہ ہے جس میں server user کو یاد رکھتا ہے۔"),

            // ===== T =====
            TechWord(381, "Testing", 'T', "آزمائش - کوڈ کو جانچنا", "Testing یہ یقینی بنانا ہے کہ code صحیح کام کرتا ہے۔"),
            TechWord(382, "Thread", 'T', "دھاگہ - execution کا راستہ", "Thread program کا ایک execution path ہے۔ کئی threads ایک ساتھ چل سکتے ہیں۔"),
            TechWord(383, "Token", 'T', "ٹوکن - محفوظ شناخت", "Token ایک encrypted string ہے جو authentication کے لیے استعمال ہوتا ہے۔"),
            TechWord(384, "Tree", 'T', "درخت - hierarchical data structure", "Tree ایک hierarchical data structure ہے جس میں root node سے branches نکلتے ہیں۔"),
            TechWord(385, "TypeScript", 'T', "ٹائپ اسکرپٹ - typed JavaScript", "TypeScript JavaScript میں types شامل کرتا ہے جس سے bugs کم ہوتے ہیں۔"),
            TechWord(386, "TDD", 'T', "ٹی ڈی ڈی - پہلے test پھر code", "TDD یعنی Test Driven Development — پہلے test لکھو پھر code جو test pass کرے۔"),
            TechWord(387, "TCP/IP", 'T', "ٹی سی پی آئی پی - انٹرنیٹ کا بنیادی پروٹوکول", "TCP/IP انٹرنیٹ کا وہ protocol suite ہے جس پر سارا internet communication ہوتا ہے۔"),
            TechWord(388, "Transpiler", 'T', "ترجمان - ایک زبان سے دوسری", "Transpiler ایک programming language کو دوسری programming language میں تبدیل کرتا ہے۔"),
            TechWord(389, "Trigger", 'T', "محرک - خودکار عمل شروع کرنا", "Trigger database میں وہ خودکار عمل ہے جو کسی event پر چلتا ہے۔"),
            TechWord(390, "Terminal", 'T', "ٹرمینل - command line ونڈو", "Terminal وہ window ہے جہاں text commands لکھ کر computer کو ہدایات دی جاتی ہیں۔"),
            TechWord(391, "Timeout", 'T', "وقت ختم - مقررہ وقت گزر جانا", "Timeout وہ حالت ہے جب کوئی operation مقررہ وقت میں مکمل نہ ہو۔"),
            TechWord(392, "Tuple", 'T', "ٹپل - غیر قابل تبدیل فہرست", "Tuple وہ collection ہے جسے بنانے کے بعد تبدیل نہیں کیا جا سکتا۔"),
            TechWord(393, "Type Casting", 'T', "قسم تبدیلی - data type بدلنا", "Type Casting ایک data type کو دوسرے میں تبدیل کرنا ہے۔"),
            TechWord(394, "Terraform", 'T', "ٹیرافارم - infrastructure کوڈ سے بنانا", "Terraform ایک tool ہے جس سے code لکھ کر cloud infrastructure بنایا جاتا ہے۔"),
            TechWord(395, "Telemetry", 'T', "دور پیمائی - system data اکٹھا کرنا", "Telemetry system کی performance اور usage data خودکار جمع کرنا ہے۔"),
            TechWord(396, "Transaction", 'T', "لین دین - مکمل یا کچھ نہیں", "Transaction database میں وہ عمل ہے جو یا تو پورا مکمل ہو یا بالکل نہ ہو۔"),
            TechWord(397, "Throughput", 'T', "پیداوار - مقررہ وقت میں کام کی مقدار", "Throughput وہ مقدار ہے جو system مقررہ وقت میں process کر سکتا ہے۔"),
            TechWord(398, "Two-Factor Auth", 'T', "دو عاملی تصدیق - دوہری حفاظت", "Two-Factor Authentication میں password کے علاوہ دوسری تصدیق بھی ہوتی ہے جیسے OTP۔"),
            TechWord(399, "Type Inference", 'T', "قسم کا اندازہ - خودکار type معلوم کرنا", "Type Inference وہ صلاحیت ہے جس سے compiler خودکار variable کا type معلوم کر لیتا ہے۔"),
            TechWord(400, "Template", 'T', "سانچہ - تیار خاکہ", "Template پہلے سے تیار ڈھانچہ ہے جسے مختلف data سے بھرا جا سکے۔"),

            // ===== U =====
            TechWord(401, "UI", 'U', "یو آئی - صارف انٹرفیس", "UI یعنی User Interface — وہ سب کچھ جو صارف دیکھتا اور استعمال کرتا ہے۔"),
            TechWord(402, "UX", 'U', "یو ایکس - صارف کا تجربہ", "UX یعنی User Experience — صارف کو app استعمال کرتے وقت کیسا محسوس ہوتا ہے۔"),
            TechWord(403, "URL", 'U', "یو آر ایل - ویب پتہ", "URL یعنی Uniform Resource Locator — انٹرنیٹ پر کسی چیز کا مکمل پتہ۔"),
            TechWord(404, "UDP", 'U', "یو ڈی پی - تیز لیکن غیر مضمون پروٹوکول", "UDP ایک fast protocol ہے لیکن delivery کی ضمانت نہیں دیتا — streaming میں استعمال ہوتا ہے۔"),
            TechWord(405, "Unit Test", 'U', "اکائی آزمائش - چھوٹے حصے کا test", "Unit Test code کے چھوٹے حصوں کو الگ الگ test کرنا ہے۔"),
            TechWord(406, "UUID", 'U', "یو یو آئی ڈی - عالمی منفرد شناخت", "UUID یعنی Universally Unique Identifier — ایک ایسا ID جو دنیا میں کہیں بھی duplicate نہ ہو۔"),
            TechWord(407, "Unix", 'U', "یونکس - قدیم OS", "Unix ایک پرانا operating system ہے جس نے Linux اور macOS کی بنیاد رکھی۔"),
            TechWord(408, "UTF-8", 'U', "یو ٹی ایف آٹھ - حروف کا کوڈ", "UTF-8 وہ encoding ہے جس میں دنیا کی تمام زبانوں کے حروف کو store کیا جا سکتا ہے۔"),
            TechWord(409, "Upload", 'U', "اپ لوڈ - server پر بھیجنا", "Upload اپنے device سے server یا internet پر data بھیجنا ہے۔"),
            TechWord(410, "Update", 'U', "تازہ کاری - بہتر version آنا", "Update software کا نیا version ہے جس میں bug fixes یا نئی features ہوتی ہیں۔"),
            TechWord(411, "Uptime", 'U', "چلنے کا وقت - system کب سے چل رہا", "Uptime وہ وقت ہے جتنا system بغیر رکے چلتا رہا۔"),
            TechWord(412, "User Story", 'U', "صارف کی کہانی - requirement کا طریقہ", "User Story Agile میں requirement لکھنے کا طریقہ ہے — بطور صارف میں یہ کرنا چاہتا ہوں۔"),
            TechWord(413, "Undo", 'U', "واپس کرنا - پچھلی حالت میں جانا", "Undo آخری action کو واپس کرنا ہے — Ctrl+Z سب کو پتہ ہے۔"),
            TechWord(414, "URI", 'U', "یو آر آئی - resource کا پتہ", "URI یعنی Uniform Resource Identifier — کسی بھی resource کی شناخت کا طریقہ۔"),
            TechWord(415, "User Agent", 'U', "صارف ایجنٹ - browser کی شناخت", "User Agent browser کی وہ string ہے جو server کو بتاتی ہے کہ کون سا browser use ہو رہا ہے۔"),
            TechWord(416, "Upcasting", 'U', "اوپر ڈالنا - parent type میں تبدیلی", "Upcasting child class object کو parent class type میں treat کرنا ہے۔"),
            TechWord(417, "Utility Function", 'U', "یوٹیلٹی فنکشن - مددگار فنکشن", "Utility Function وہ چھوٹا function ہے جو عام مددگار کام کرتا ہے اور کہیں بھی استعمال ہو سکتا ہے۔"),
            TechWord(418, "UI Thread", 'U', "یو آئی دھاگہ - اسکرین کا دھاگہ", "UI Thread وہ main thread ہے جو Android میں UI update کرتا ہے۔ اسے block نہیں کرنا چاہیے۔"),
            TechWord(419, "Unified Modeling", 'U', "متحدہ ماڈلنگ - سسٹم کی تصویر", "UML یعنی Unified Modeling Language — software design کو diagrams میں دکھانے کا طریقہ۔"),
            TechWord(420, "Use Case", 'U', "استعمال کا معاملہ - کیسے استعمال ہوگا", "Use Case بتاتا ہے کہ صارف system کو کس مقصد کے لیے استعمال کرتا ہے۔"),

            // ===== V =====
            TechWord(421, "Variable", 'V', "متغیر - قدر رکھنے کی جگہ", "Variable ایک نام ہے جو کسی قدر کو store کرتا ہے اور بدل سکتا ہے۔"),
            TechWord(422, "Version Control", 'V', "ورژن کنٹرول - تبدیلیوں کا ریکارڈ", "Version Control system کوڈ کی تمام تبدیلیوں کا ریکارڈ رکھتا ہے۔ Git مشہور ہے۔"),
            TechWord(423, "Virtual Machine", 'V', "ورچوئل مشین - نقلی کمپیوٹر", "Virtual Machine ایک software ہے جو ایک کمپیوٹر کے اندر دوسرا کمپیوٹر چلاتا ہے۔"),
            TechWord(424, "Vue.js", 'V', "وی یو جے ایس - UI framework", "Vue.js ایک progressive JavaScript framework ہے جو interactive UIs بنانے کے لیے استعمال ہوتا ہے۔"),
            TechWord(425, "Validation", 'V', "تصدیق - data کی جانچ", "Validation یہ چیک کرنا ہے کہ input data درست format میں ہے۔"),
            TechWord(426, "Variable Scope", 'V', "متغیر کا دائرہ", "Variable Scope بتاتا ہے کہ variable کو کہاں سے access کیا جا سکتا ہے۔"),
            TechWord(427, "Versioning", 'V', "ورژن بندی - versions کا نظام", "Versioning software کو مختلف versions میں track کرنا ہے جیسے v1.0، v2.0۔"),
            TechWord(428, "View Model", 'V', "ویو ماڈل - UI اور data کا درمیان", "ViewModel Android میں UI اور data کے درمیان layer ہے جو data رکھتا ہے۔"),
            TechWord(429, "VPN", 'V', "وی پی این - محفوظ ورچوئل نیٹ ورک", "VPN یعنی Virtual Private Network — محفوظ encrypted tunnel سے internet استعمال کرنا۔"),
            TechWord(430, "Void", 'V', "خالی - کچھ واپس نہ کرنا", "Void function return type ہے جو بتاتا ہے کہ یہ function کوئی value واپس نہیں کرتا۔"),
            TechWord(431, "Vector", 'V', "ویکٹر - سمت والی مقدار", "Vector mathematics میں سمت اور مقدار دونوں والی quantity ہے۔ Game development میں استعمال ہوتا ہے۔"),
            TechWord(432, "Verbose", 'V', "تفصیلی - ضرورت سے زیادہ معلومات", "Verbose mode میں system بہت تفصیلی output دیتا ہے — debugging میں مددگار۔"),
            TechWord(433, "Virtual DOM", 'V', "ورچوئل ڈوم - React کی تیز UI", "Virtual DOM React میں actual DOM کی virtual copy ہے جو UI updates کو optimize کرتی ہے۔"),
            TechWord(434, "Vulnerability", 'V', "کمزوری - حفاظتی خامی", "Vulnerability system میں وہ خامی ہے جسے hackers استعمال کر سکتے ہیں۔"),
            TechWord(435, "VCS", 'V', "وی سی ایس - ورژن کنٹرول سسٹم", "VCS وہ system ہے جو code کی تبدیلیوں کا ریکارڈ رکھتا ہے۔ Git ایک VCS ہے۔"),
            TechWord(436, "Virtualization", 'V', "مجازی سازی - ایک پر کئی", "Virtualization ایک physical hardware پر کئی virtual systems چلانا ہے۔"),
            TechWord(437, "Visual Studio", 'V', "ویژوئل اسٹوڈیو - Microsoft کا IDE", "Visual Studio Microsoft کا IDE ہے جو کئی programming languages support کرتا ہے۔"),
            TechWord(438, "VLAN", 'V', "وی لین - ورچوئل لوکل نیٹ ورک", "VLAN ایک logical network ہے جو physical network کو virtual حصوں میں تقسیم کرتا ہے۔"),
            TechWord(439, "Value Object", 'V', "قدر آبجیکٹ - صرف قدر والا", "Value Object وہ object ہے جس کی پہچان اس کی value سے ہو، identity سے نہیں۔"),
            TechWord(440, "Vendor Lock-in", 'V', "فروش کا قفل - ایک پر منحصر", "Vendor Lock-in وہ حالت ہے جب آپ کا سسٹم کسی ایک vendor پر اس قدر انحصار کرے کہ چھوڑنا مشکل ہو۔"),

            // ===== W =====
            TechWord(441, "Webpack", 'W', "ویب پیک - فائلیں جوڑنے والا", "Webpack ایک module bundler ہے جو JS اور CSS files کو ملا کر optimize کرتا ہے۔"),
            TechWord(442, "WebSocket", 'W', "ویب ساکٹ - مسلسل رابطہ", "WebSocket server اور browser کے درمیان مسلسل دو طرفہ connection ہے۔"),
            TechWord(443, "White Box Testing", 'W', "سفید خانہ آزمائش - کوڈ جان کر test", "White Box Testing میں tester کو code کی اندرونی ساخت معلوم ہوتی ہے۔"),
            TechWord(444, "Wireframe", 'W', "تار کا خاکہ - UI کا ابتدائی خاکہ", "Wireframe UI کا ابتدائی خاکہ ہے جس میں رنگ اور images نہیں ہوتیں، صرف layout ہوتا ہے۔"),
            TechWord(445, "Workflow", 'W', "کام کا بہاؤ - کاموں کی ترتیب", "Workflow ایک مقصد حاصل کرنے کے لیے کاموں کی مقررہ ترتیب ہے۔"),
            TechWord(446, "Widget", 'W', "وجٹ - UI کا چھوٹا حصہ", "Widget UI کا ایک چھوٹا حصہ ہے جیسے button، text field یا clock۔"),
            TechWord(447, "Web Server", 'W', "ویب سرور - ویب سائٹ کا گھر", "Web Server وہ software ہے جو HTTP requests receive کر کے web pages بھیجتا ہے۔"),
            TechWord(448, "WAN", 'W', "وین - وسیع نیٹ ورک", "WAN یعنی Wide Area Network — بڑے جغرافیائی علاقے میں پھیلا ہوا network جیسے internet۔"),
            TechWord(449, "Waterfall Model", 'W', "آبشار ماڈل - ترتیب سے ڈویلپمنٹ", "Waterfall Model وہ development approach ہے جس میں ہر مرحلہ مکمل ہونے پر اگلا شروع ہوتا ہے۔"),
            TechWord(450, "WebAssembly", 'W', "ویب اسمبلی - browser میں تیز code", "WebAssembly browser میں near-native speed پر code چلانے کا format ہے۔"),
            TechWord(451, "Web Scraping", 'W', "ویب کھرچنا - ویب سے data نکالنا", "Web Scraping websites سے خودکار data نکالنے کا عمل ہے۔"),
            TechWord(452, "White Space", 'W', "سفید جگہ - خالی جگہ", "White Space code میں وہ خالی جگہ ہے جو readability کے لیے استعمال ہوتی ہے۔"),
            TechWord(453, "Wrapper", 'W', "لپیٹنے والا - اضافی layer", "Wrapper ایک class یا function ہے جو کسی اور کو wrap کر کے اضافی functionality دیتا ہے۔"),
            TechWord(454, "Write Once Run Anywhere", 'W', "ایک بار لکھو ہر جگہ چلاؤ", "WORA Java کا اصول ہے کہ ایک بار لکھا کوڈ ہر OS پر چلے گا۔"),
            TechWord(455, "WebRTC", 'W', "ویب آر ٹی سی - براہ راست رابطہ", "WebRTC browser سے browser کا direct real-time communication ہے جیسے video call۔"),
            TechWord(456, "Web3", 'W', "ویب تین - نیا انٹرنیٹ", "Web3 blockchain پر مبنی decentralized internet کا تصور ہے۔"),
            TechWord(457, "Webhook", 'W', "ویب ہک - خودکار اطلاع", "Webhook وہ URL ہے جسے کوئی event ہونے پر automatically call کیا جاتا ہے۔"),
            TechWord(458, "Wearable Tech", 'W', "پہننے والی ٹیکنالوجی", "Wearable Tech وہ devices ہیں جو جسم پر پہنے جاتے ہیں جیسے smartwatch۔"),
            TechWord(459, "Watchdog", 'W', "نگہبان - system کی نگرانی", "Watchdog ایک monitoring mechanism ہے جو system fail ہونے پر خودکار restart کرتا ہے۔"),
            TechWord(460, "WAF", 'W', "ڈبلیو اے ایف - ویب حفاظتی دیوار", "WAF یعنی Web Application Firewall — web attacks سے بچانے والا security tool۔"),

            // ===== X =====
            TechWord(461, "XML", 'X', "ایکس ایم ایل - ڈیٹا کا ڈھانچہ", "XML یعنی Extensible Markup Language — data کو structured format میں store کرنے کا طریقہ۔"),
            TechWord(462, "XSS", 'X', "ایکس ایس ایس - ویب حملہ", "XSS یعنی Cross Site Scripting — وہ حملہ جس میں website پر malicious code inject کیا جاتا ہے۔"),
            TechWord(463, "XSLT", 'X', "ایکس ایس ایل ٹی - XML تبدیل کرنا", "XSLT XML کو دوسرے format جیسے HTML میں تبدیل کرنے کا language ہے۔"),
            TechWord(464, "XPath", 'X', "ایکس پاتھ - XML میں راستہ", "XPath XML document میں nodes ڈھونڈنے کی language ہے۔"),
            TechWord(465, "Xamarin", 'X', "زیمرین - cross platform mobile", "Xamarin Microsoft کا framework ہے جس سے C# میں iOS اور Android apps بنتی ہیں۔"),
            TechWord(466, "XMPP", 'X', "ایکس ایم پی پی - messaging protocol", "XMPP instant messaging کا open protocol ہے جو WhatsApp نے ابتدا میں استعمال کیا۔"),
            TechWord(467, "X86", 'X', "ایکس 86 - processor architecture", "x86 Intel processors کی architecture ہے جو آج زیادہ تر PCs میں ہے۔"),
            TechWord(468, "XHTML", 'X', "ایکس ایچ ٹی ایم ایل - سخت HTML", "XHTML وہ HTML ہے جو XML کے قواعد کے مطابق لکھی گئی ہو۔"),
            TechWord(469, "XOR", 'X', "ایکس او آر - logical operation", "XOR یعنی Exclusive OR — وہ logic جو دونوں different ہوں تو true دیتا ہے۔"),
            TechWord(470, "XSRF", 'X', "ایکس ایس آر ایف - جعلی request", "XSRF یعنی Cross Site Request Forgery — وہ حملہ جس میں صارف کی طرف سے جعلی request بھیجی جاتی ہے۔"),
            TechWord(471, "X-Axis", 'X', "افقی محور - گراف کی سیدھی لائن", "X-Axis گراف کی افقی لائن ہے۔ Data visualization میں بنیادی تصور۔"),
            TechWord(472, "XML Schema", 'X', "ایکس ایم ایل اسکیما - XML کا خاکہ", "XML Schema بتاتا ہے کہ XML document کیسا ہونا چاہیے۔"),
            TechWord(473, "XCTest", 'X', "ایکس سی ٹیسٹ - iOS testing", "XCTest Apple کا testing framework ہے iOS اور macOS apps کے لیے۔"),
            TechWord(474, "XLIFF", 'X', "ایکس ایل آئی ایف ایف - ترجمے کا فارمیٹ", "XLIFF localization files کا standard format ہے۔"),
            TechWord(475, "Xcode", 'X', "ایکس کوڈ - Apple کا IDE", "Xcode Apple کا IDE ہے جس میں iOS اور macOS apps بنائی جاتی ہیں۔"),
            TechWord(476, "X-Frame-Options", 'X', "ایکس فریم - clickjacking روکنا", "X-Frame-Options HTTP header ہے جو website کو iframe میں load ہونے سے روکتا ہے۔"),
            TechWord(477, "XML Parsing", 'X', "ایکس ایم ایل تجزیہ - XML پڑھنا", "XML Parsing XML document کو پڑھ کر structured data میں بدلنا ہے۔"),
            TechWord(478, "XMPP Server", 'X', "ایکس ایم پی پی سرور", "XMPP Server real-time messaging کے لیے XMPP protocol چلانے والا server ہے۔"),
            TechWord(479, "X11", 'X', "ایکس گیارہ - Linux کا GUI نظام", "X11 Linux میں graphical interface چلانے کا windowing system ہے۔"),
            TechWord(480, "XSDF", 'X', "ایکس ایس ڈی ایف - ڈیٹا فارمیٹ", "XSDF XML Schema Definition Format ہے جو XML کی ساخت define کرتا ہے۔"),

            // ===== Y =====
            TechWord(481, "YAML", 'Y', "یاملا - ترتیب فائل کا فارمیٹ", "YAML ایک human-readable data format ہے جو configuration files میں استعمال ہوتا ہے۔"),
            TechWord(482, "Yarn", 'Y', "یارن - package manager", "Yarn JavaScript کے لیے fast اور reliable package manager ہے۔"),
            TechWord(483, "Yum", 'Y', "یم - Linux package manager", "Yum RedHat Linux کا package manager ہے جو software install کرتا ہے۔"),
            TechWord(484, "YAGNI", 'Y', "یاگنی - ضرورت سے پہلے مت بنائو", "YAGNI یعنی You Ain't Gonna Need It — جو ابھی نہیں چاہیے وہ مت بنائو۔"),
            TechWord(485, "YSOD", 'Y', "وائی ایس او ڈی - error صفحہ", "YSOD یعنی Yellow Screen of Death — ASP.NET میں error آنے پر دکھنے والا پیلا صفحہ۔"),
            TechWord(486, "Y-Axis", 'Y', "عمودی محور - گراف کی کھڑی لائن", "Y-Axis گراف کی vertical لائن ہے جو قدریں دکھاتی ہے۔"),
            TechWord(487, "Yield", 'Y', "پیداوار - generator سے قدر دینا", "Yield keyword generator function میں ایک قدر واپس کرتا ہے اور function رک جاتا ہے۔"),
            TechWord(488, "You Aren't Gonna Need It", 'Y', "ابھی نہیں چاہیے", "YAGNI اصول کہتا ہے کہ صرف وہی بنائو جو ابھی ضروری ہو — مستقبل کے لیے پہلے سے مت بنائو۔"),
            TechWord(489, "YML", 'Y', "وائی ایم ایل - YAML کا extension", "YML وہی YAML ہے — صرف file extension مختصر ہے۔"),
            TechWord(490, "Yocto Project", 'Y', "یاکٹو پروجیکٹ - embedded Linux", "Yocto Project embedded Linux systems بنانے کا framework ہے۔"),
            TechWord(491, "Y Combinator", 'Y', "وائی کمبینیٹر - مشہور startup", "Y Combinator مشہور startup accelerator ہے جس نے Dropbox، Airbnb جیسی کمپنیاں بنائیں۔"),
            TechWord(492, "YAML Front Matter", 'Y', "یاملا فرنٹ میٹر - ابتدائی معلومات", "YAML Front Matter static site generators میں page کے بارے میں metadata رکھنے کا طریقہ ہے۔"),
            TechWord(493, "Yarnlock", 'Y', "یارن لاک - package versions لاک کرنا", "yarn.lock file تمام packages کے exact versions محفوظ کرتی ہے۔"),
            TechWord(494, "YouTube API", 'Y', "یوٹیوب اے پی آئی", "YouTube Data API سے app میں YouTube videos کا data لایا جا سکتا ہے۔"),
            TechWord(495, "Yellow Screen", 'Y', "پیلی اسکرین - error صفحہ", "Yellow Screen debugging کے دوران error information دکھانے والا صفحہ ہے۔"),
            TechWord(496, "Yottabyte", 'Y', "یوٹا بائٹ - بہت بڑا ڈیٹا", "Yottabyte ڈیٹا کی بہت بڑی اکائی ہے — 10^24 bytes۔"),
            TechWord(497, "Year 2038 Problem", 'Y', "سال 2038 مسئلہ", "32-bit Unix timestamps 2038 میں overflow ہو جائیں گے — Y2K جیسا مسئلہ۔"),
            TechWord(498, "YMCA Pattern", 'Y', "کوڈ پیٹرن", "ایک unofficial code pattern جو سیکھنے والوں کے لیے basic patterns سمجھنے میں مدد دیتا ہے۔"),
            TechWord(499, "Yield Keyword", 'Y', "yield کی ورڈ - generator", "Python اور JavaScript میں yield generator function کو pause کرتا ہے اور value produce کرتا ہے۔"),
            TechWord(500, "YOLO", 'Y', "یولو - بلا جانچ deploy کرنا", "YOLO یعنی You Only Live Once — testing کے بغیر directly production deploy کرنا (غلط عمل)۔"),

            // ===== Z =====
            TechWord(501, "Zero Day", 'Z', "صفر دن - نئی کمزوری", "Zero Day وہ vulnerability ہے جو ابھی discover ہوئی ہو اور patch نہ ہوئی ہو۔"),
            TechWord(502, "ZIP", 'Z', "زپ - فائل دبانا", "ZIP file compression format ہے جو فائلوں کو چھوٹا کرتا ہے۔"),
            TechWord(503, "Zombie Process", 'Z', "زومبی عمل - مردہ لیکن موجود", "Zombie Process وہ process ہے جو ختم ہو گئی ہو لیکن process table سے نہ ہٹی ہو۔"),
            TechWord(504, "ZooKeeper", 'Z', "زو کیپر - distributed coordination", "Apache ZooKeeper distributed applications کو coordinate کرنے کا service ہے۔"),
            TechWord(505, "Zero Trust", 'Z', "صفر اعتماد - کسی پر بھروسہ نہیں", "Zero Trust security model ہے جس میں کسی بھی request کو خودکار trusted نہیں مانا جاتا۔"),
            TechWord(506, "Zsh", 'Z', "زیڈ شیل - terminal shell", "Zsh ایک powerful command line shell ہے جو macOS کا default shell ہے۔"),
            TechWord(507, "Z-Index", 'Z', "زی انڈیکس - CSS میں تہہ", "Z-Index CSS property ہے جو elements کی layering ترتیب define کرتی ہے۔"),
            TechWord(508, "Zero-Based Indexing", 'Z', "صفر سے شروع - arrays کی گنتی", "Zero-Based Indexing میں arrays کا پہلا element index 0 پر ہوتا ہے نہ کہ 1 پر۔"),
            TechWord(509, "ZODB", 'Z', "زیڈ او ڈی بی - Python object database", "ZODB Python کا object oriented database ہے۔"),
            TechWord(510, "Zone.js", 'Z', "زون جے ایس - Angular کا core", "Zone.js Angular میں async operations کو track کرنے کی library ہے۔"),
            TechWord(511, "Zendesk", 'Z', "زین ڈیسک - customer support", "Zendesk customer support management platform ہے۔"),
            TechWord(512, "ZFS", 'Z', "زیڈ ایف ایس - advanced file system", "ZFS ایک advanced file system ہے جو data integrity اور compression provide کرتا ہے۔"),
            TechWord(513, "Zigbee", 'Z', "زگ بی - IoT رابطہ", "Zigbee کم power والا wireless protocol ہے جو IoT devices میں استعمال ہوتا ہے۔"),
            TechWord(514, "Zero Downtime", 'Z', "صفر وقفہ - بغیر رکے deploy", "Zero Downtime Deployment میں application رکے بغیر update ہو جاتی ہے۔"),
            TechWord(515, "Z-Wave", 'Z', "زی ویو - smart home protocol", "Z-Wave smart home devices کا wireless communication protocol ہے۔"),
            TechWord(516, "Zoning", 'Z', "زوننگ - حصوں میں تقسیم", "Zoning network یا storage کو حصوں میں تقسیم کرنا ہے۔"),
            TechWord(517, "Zero Copy", 'Z', "صفر نقل - direct data transfer", "Zero Copy وہ technique ہے جس میں data copy کیے بغیر directly transfer ہو۔"),
            TechWord(518, "Zoom API", 'Z', "زوم اے پی آئی", "Zoom API سے app میں video meetings integrate کی جا سکتی ہیں۔"),
            TechWord(519, "ZMQ", 'Z', "زیڈ ایم کیو - messaging library", "ZeroMQ ایک high-performance messaging library ہے۔"),
            TechWord(520, "Z-Score", 'Z', "زی اسکور - اعداد و شمار", "Z-Score بتاتا ہے کہ کوئی قدر average سے کتنے standard deviations دور ہے۔")
        )
    }
}
package com.myphysique.app

import android.content.Intent
import android.net.Uri
import java.util.Calendar
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

private val Background = Color(0xFF070D09)
private val SurfaceDark = Color(0xFF111A14)
private val Green = Color(0xFF72D94B)
private val Muted = Color(0xFFA9B5AA)
private val SurfaceRaised = Color(0xFF1A241D)

data class RoutineBlock(val time: String, val title: String, val detail: String = "")
data class MealDay(val day: String, val breakfast: String, val lunch: String, val dinner: String, val snack: String)
data class BookItem(val title: String, val author: String, val category: String, val pages: String, val note: String, val publicDomain: Boolean = false, val pdfUrl: String? = null)
private val starterBooks = listOf(
 BookItem("گلستان سعدی","سعدی شیرازی","ادبیات کلاسیک فارسی","۲۰۴ صفحه","نسخه اسکن‌شدهٔ فارسی با وضعیت مالکیت عمومی در ویکی‌انبار؛ PDF از منبع اصلی باز می‌شود.",true,"https://upload.wikimedia.org/wikipedia/commons/7/70/GolestaneSadi.pdf"),
 BookItem("مثنوی معنوی","مولانا جلال‌الدین بلخی","ادبیات و عرفان","۶۵۰ صفحه","نسخهٔ قدیمی فارسی معرفی‌شده در ویکی‌انبار به‌عنوان مالکیت عمومی؛ حجم فایل بالاست.",true,"https://commons.wikimedia.org/wiki/Special:Redirect/file/MasnaviManavi.pdf"),
 BookItem("شاهنامه · دیباچه ژول مول","فردوسی","حماسه و تاریخ ادبیات","۱۷۰ صفحه","نسخهٔ اسکن‌شدهٔ دیباچه؛ نسخهٔ تصحیح ژول مول. فایل PDF از ویکی‌انبار باز می‌شود.",true,"https://commons.wikimedia.org/wiki/Special:Redirect/file/Shahnameh-Jules_Mohl-00.pdf"),
 BookItem("پیرمرد و دریا","ارنست همینگوی","رمان کوتاه","حدود ۱۰۰ صفحه","داستانی موجز درباره پایداری و شکست؛ نسخه ترجمه را با کیفیت ادبی بسنج."),
 BookItem("مرگ ایوان ایلیچ","لئو تولستوی","ادبیات و فلسفه","حدود ۱۰۰ صفحه","روایت کوتاه درباره زندگی، مرگ و ارزش‌های واقعی."),
 BookItem("مسخ","فرانتس کافکا","رمان کوتاه","حدود ۸۰ صفحه","برای تأمل درباره بیگانگی، خانواده و جامعه."),
 BookItem("بیگانه","آلبر کامو","رمان و فلسفه","حدود ۱۲۰ صفحه","رمان کوتاه؛ بهتر است با یادداشت‌برداری از مضمون‌ها خوانده شود."),
 BookItem("قلعه حیوانات","جورج اورول","ادبیات و سیاست","حدود ۱۲۰ صفحه","تمثیلی درباره قدرت و فساد؛ از ترجمه معتبر استفاده کن."),
 BookItem("رساله‌ای درباره تساهل","جان لاک","فلسفه و سیاست","نسخه‌ها متفاوت‌اند","متن کلاسیک درباره مدارا و حکومت؛ دشوارتر از رمان‌ها.", true),
 BookItem("در باب کوتاهی زندگی","سنکا","فلسفه عملی","حدود ۶۰ صفحه","متنی کوتاه رواقی درباره زمان و شیوه زیستن.", true),
 BookItem("هنر جنگ","سون تزو","استراتژی","حدود ۱۰۰ صفحه","متن کلاسیک؛ آن را انتقادی و در بافت تاریخی بخوان.", true),
 BookItem("گفتار در روش","رنه دکارت","فلسفه و تفکر","حدود ۱۰۰ صفحه","تمرین شک روشمند و استدلال؛ مطالعه آهسته لازم دارد.", true),
 BookItem("درباره آزادی","جان استوارت میل","فلسفه سیاسی","حدود ۱۵۰ صفحه","برای فهم آزادی فردی و حدود مداخله قدرت.")
)
data class StudyWeek(val focus:String)
private val studyWeeks = listOf(
 StudyWeek("مدنی: اشخاص، اهلیت، حجر و اقامتگاه"),
 StudyWeek("مدنی: اموال، مالکیت و حقوق عینی"),
 StudyWeek("مدنی: شرایط صحت معاملات و تشکیل عقد"),
 StudyWeek("مدنی: قصد، رضا، اکراه و اشتباه"),
 StudyWeek("مدنی: شروط ضمن عقد و آثار قرارداد"),
 StudyWeek("مدنی: سقوط تعهدات و مسئولیت مدنی"),
 StudyWeek("مدنی: بیع، خیارات و تسلیم"),
 StudyWeek("مدنی: اجاره، صلح، هبه، قرض و ودیعه"),
 StudyWeek("مدنی: وکالت، جعاله، شرکت، مضاربه و رهن"),
 StudyWeek("مدنی: خانواده، نکاح، طلاق، ارث و وصیت"),
 StudyWeek("آیین دادرسی مدنی: صلاحیت و مراجع قضایی"),
 StudyWeek("آیین دادرسی مدنی: دادخواست، بهای خواسته و ابلاغ"),
 StudyWeek("آیین دادرسی مدنی: ایرادات و تأمین خواسته"),
 StudyWeek("آیین دادرسی مدنی: ادله اثبات و اسناد"),
 StudyWeek("آیین دادرسی مدنی: جریان دادرسی، رأی و قرار"),
 StudyWeek("آیین دادرسی مدنی: طرق شکایت از آرا"),
 StudyWeek("آیین دادرسی مدنی: اجرای احکام و داوری"),
 StudyWeek("تجارت: تاجر، اعمال تجاری و شرکت سهامی"),
 StudyWeek("تجارت: انواع شرکت‌ها، انحلال و تصفیه"),
 StudyWeek("تجارت: برات، سفته، چک و مسئولیت‌ها"),
 StudyWeek("تجارت: توقف و ورشکستگی"),
 StudyWeek("جزای عمومی: قانونی بودن، قلمرو و عناصر جرم"),
 StudyWeek("جزای عمومی: سوءنیت و موانع مسئولیت"),
 StudyWeek("جزای عمومی: شروع، مشارکت، معاونت، تعدد و تکرار"),
 StudyWeek("جزای اختصاصی: جرایم علیه اشخاص و اموال"),
 StudyWeek("آیین دادرسی کیفری: صلاحیت، ضابطان و تعقیب"),
 StudyWeek("آیین دادرسی کیفری: تحقیقات، حقوق متهم و قرارها"),
 StudyWeek("آیین دادرسی کیفری: محاکمه، اعتراض و اجرای احکام"),
 StudyWeek("حقوق اساسی و متون فقه: اصول، نهادها و متن‌خوانی"),
 StudyWeek("دروس اختصاصی مسیر آزمون و جمع‌بندی جامع")
)

data class ExamSubject(val name:String,val priority:String,val focus:String,val method:String,val books:String)
private val examSubjects = listOf(
 ExamSubject("حقوق مدنی","اولویت بسیار بالا · ضریب ۳ در چرخه‌های اخیر","اشخاص، اموال، قواعد عمومی قراردادها، تعهدات، مسئولیت مدنی، عقود معین، خانواده، ارث و وصیت؛ همراه قوانین خاصِ دفترچه همان سال.","ابتدا درسنامه یک مبحث؛ سپس مواد قانونی همان مبحث؛ بعد تست طبقه‌بندی‌شده و تحلیل تک‌تک گزینه‌ها؛ در پایان مرور فاصله‌دار.","قانون مدنی و قوانین خاص اعلامی؛ یک درسنامه جامع معتبر (برای نمونه آثار آموزشی کاتوزیان یا مجموعه‌های آزمونی معتبر)؛ یک بانک تست پاسخ‌تشریحی."),
 ExamSubject("آیین دادرسی مدنی","اولویت بسیار بالا · ضریب ۳","صلاحیت، دادخواست، ابلاغ، ایرادات، ادله، جریان دادرسی، رأی، طرق شکایت، اجرای احکام و داوری.","نمودار مراحل دادرسی بساز؛ مهلت‌ها و ضمانت اجراها را فلش‌کارت کن؛ مواد را با تست سناریومحور تثبیت کن.","قانون آیین دادرسی مدنی و قوانین مرتبطِ اعلامی؛ درسنامه معتبر مانند آثار دکتر عبدالله شمس؛ بانک تست تشریحی."),
 ExamSubject("حقوق تجارت","اولویت بالا · ضریب ۲","تاجر و اعمال تجاری، شرکت‌ها، اسناد تجاری، ورشکستگی و قوانین خاصِ مندرج در دفترچه.","تعریف‌ها و آثار را جدولی مقایسه کن؛ شرکت‌ها و مسئولیت شرکا را با جدول؛ اسناد تجاری را با مسئله و تست تمرین کن.","قانون تجارت و قوانین خاص؛ درسنامه معتبر مانند آثار دکتر ربیعا اسکینی؛ تست طبقه‌بندی‌شده."),
 ExamSubject("حقوق جزای عمومی و اختصاصی","اولویت بالا · ضریب ۲","قانونی بودن جرم و مجازات، ارکان جرم، شروع و معاونت و مشارکت، تعدد و تکرار، مسئولیت کیفری، حدود و قصاص و دیات و تعزیرات، جرایم خاصِ منبع.","هر عنوان را با عناصر قانونی، مادی و روانی خلاصه کن؛ مواد قانون مجازات اسلامی را کنار نظریه و تست بخوان؛ تفاوت‌های مشابه را جدولی کن.","قانون مجازات اسلامی و قوانین جزایی خاصِ دفترچه؛ درسنامه‌های معتبر مانند اردبیلی (عمومی) و میرمحمدصادقی (اختصاصی)؛ تست تشریحی."),
 ExamSubject("آیین دادرسی کیفری","اولویت بالا · ضریب ۲","صلاحیت، ضابطان، تحقیقات مقدماتی، قرارها، حقوق دفاعی، ادله، کیفرخواست، محاکمه، اعتراض و اجرای احکام کیفری.","فرایند پرونده را از کشف جرم تا اجرای حکم ترسیم کن؛ اختیارات مقام‌ها، مهلت‌ها و اعتراض‌ها را مقایسه کن؛ تست سناریویی بزن.","قانون آیین دادرسی کیفری و قوانین مکملِ اعلامی؛ درسنامه معتبر مانند آثار دکتر علی خالقی؛ بانک تست."),
 ExamSubject("حقوق اساسی","اولویت متوسط · ضریب ۱","اصول قانون اساسی، حقوق ملت، قوای سه‌گانه، رهبری، شورای نگهبان، مجمع تشخیص، قوه قضاییه و بازنگری.","اصل‌ها را موضوعی دسته‌بندی کن؛ نهادها و صلاحیت‌ها را در جدول مقایسه‌ای بخوان؛ تست‌های مفهومی بزن.","متن قانون اساسی و قوانینِ منبع؛ یک جزوه جامع و به‌روز حقوق اساسی."),
 ExamSubject("اصول فقه و متون فقه / حقوق ثبت","بسته به آزمون هدف","کانون: اصول استنباط و متون فقه؛ مرکز وکلا: متون فقه و حقوق ثبت طبق دفترچه‌های اخیر. ابواب و محدوده دقیق باید از دفترچه همان سال استخراج شود.","فعلاً هفته‌ای دو نوبت آشنایی پایه؛ پس از تعیین آزمون هدف، زمان و منبع دقیق تخصیص بده.","اصول فقه: مباحث الفاظ، عام و خاص، مطلق و مقید، امارات و اصول عملیه. متون فقه و ثبت: فقط ابواب و قوانین مصرح در دفترچه رسمی.")
)

private val weeklyMeals = listOf(
 MealDay("شنبه","۲ عدد تخم‌مرغ + نان؛ خیار یا گوجه در صورت موجود بودن","عدس‌پلو ساده با کشمش اختیاری؛ عدس را زیادتر و برنج را متعادل بگیر","عدس‌پلو (دو سهم بپز؛ سهم دوم برای ناهار یکشنبه)","ماست یا یک مشت کوچک بادام‌زمینی"),
 MealDay("یکشنبه","نان + ماست + ۱ عدد تخم‌مرغ آب‌پز","باقی‌مانده عدس‌پلوی دیشب","ماکارونی با سویا و پیاز (دو سهم؛ سهم دوم برای ناهار دوشنبه)","یک عدد موز یا میوه فصلی ارزان"),
 MealDay("دوشنبه","۲ عدد تخم‌مرغ + نان","باقی‌مانده ماکارونی با سویا","خوراک سیب‌زمینی و تخم‌مرغ با نان (دو سهم؛ سهم دوم برای ناهار سه‌شنبه)","ماست یا شیر، به اندازه توان خرید"),
 MealDay("سه‌شنبه","نان + پنیر یا ماست؛ در صورت امکان ۱ تخم‌مرغ","باقی‌مانده خوراک سیب‌زمینی و تخم‌مرغ","خوراک لوبیا یا نخود با نان (دو سهم؛ سهم دوم برای ناهار چهارشنبه)","بادام‌زمینی یا میوه فصلی"),
 MealDay("چهارشنبه","۲ عدد تخم‌مرغ + نان","باقی‌مانده خوراک لوبیا یا نخود","برنج و مرغ کم‌حجم همراه سویا/عدس (دو سهم؛ سهم دوم برای ناهار پنجشنبه)","ماست یا شیر؛ در صورت گرانی حذف و از حبوبات وعده‌ها استفاده کن"),
 MealDay("پنجشنبه","نان + ماست + ۱ تا ۲ عدد تخم‌مرغ","باقی‌مانده برنج و مرغ","کوکو سیب‌زمینی یا املت گوجه با نان (دو سهم؛ سهم دوم برای ناهار جمعه)","یک مشت کوچک بادام‌زمینی یا میوه فصلی"),
 MealDay("جمعه","عدسی یا لوبیای پخته از قبل + نان","باقی‌مانده کوکو یا املت","سوپ غلیظ عدس و سیب‌زمینی با نان (دو سهم؛ سهم دوم برای ناهار شنبه)","ماست یا تخم‌مرغ آب‌پز")
)

data class Exercise(
    val name: String, val sets: String, val reps: String,
    val note: String = "", val muscles: String, val level: String,
    val setup: String, val steps: String, val breathing: String,
    val errors: String, val alternative: String
)

private val plans = listOf(
 "روز اول · سینه و بازو" to listOf(
  Exercise("شنا معمولی","3","8–15",muscles="سینه، پشت‌بازو، بخش جلویی شانه و میان‌تنه",level="مبتدی تا متوسط",setup="کف دست‌ها کمی بازتر از عرض شانه و زیر خط سینه؛ بدن از سر تا پاشنه در یک خط.",steps="۱) شکم و باسن را منقبض کن. ۲) آرنج‌ها را حدود ۳۰ تا ۴۵ درجه از تنه دور کن و سینه را کنترل‌شده پایین ببر. ۳) پیش از افتادن لگن، زمین را فشار بده و بالا بیا.",breathing="هنگام پایین رفتن دم؛ هنگام فشار دادن زمین و بالا آمدن بازدم.",errors="افتادن یا بالا رفتن لگن، باز شدن بیش از حد آرنج‌ها، نیمه‌کاره رفتن دامنه و جلو بردن سر.",alternative="شنا روی زانو یا شنا با دست روی سطح بلند و محکم."),
  Exercise("شنا دست جمع","3","6–12","برای پشت‌بازو؛ در صورت سختی روی زانو",muscles="پشت‌بازو، سینه و جلوی شانه",level="متوسط",setup="دست‌ها نزدیک‌تر از عرض شانه؛ فاصله را آن‌قدر کم نکن که مچ یا شانه درد بگیرد.",steps="۱) بدن را صاف نگه دار. ۲) آرنج‌ها را نزدیک‌تر به پهلو خم کن. ۳) سینه را پایین ببر و با فشار کف دست‌ها برگرد.",breathing="پایین رفتن دم؛ بالا آمدن بازدم.",errors="چسباندن اجباری دست‌ها، باز شدن آرنج‌ها، افتادن کمر یا کوتاه کردن دامنه.",alternative="شنا دست جمع روی زانو یا شنا دست جمع با تکیه دست روی میز ثابت."),
  Exercise("شنا پای بالا","3","6–12",muscles="بخش بالایی سینه، جلوی شانه و پشت‌بازو",level="متوسط تا پیشرفته",setup="پاها روی سطح محکم و کوتاه؛ دست‌ها روی زمین و بدن یک خط.",steps="۱) شکم را سفت کن. ۲) سینه را بین دست‌ها پایین ببر. ۳) بدون قوس دادن کمر به بالا برگرد.",breathing="پایین رفتن دم؛ بالا آمدن بازدم.",errors="استفاده از ارتفاع زیاد، قوس کمر، پایین بردن سر به‌جای سینه و باز شدن آرنج‌ها.",alternative="شنا معمولی یا شنا با دست روی سطح بلند."),
  Exercise("جلو بازو ایزومتریک با حوله","3","20–30 ثانیه",muscles="جلو بازو و عضلات خم‌کننده آرنج",level="مبتدی",setup="وسط حوله را زیر یک پا قرار بده و دو سر آن را با دست بگیر؛ آرنج کنار تنه.",steps="۱) آرنج را حدود ۹۰ درجه نگه دار. ۲) با دست به بالا بکش و با پا مقاومت ایجاد کن. ۳) بدون حرکت مفصل، فشار یکنواخت حفظ کن؛ سپس سمت دیگر.",breathing="آرام و پیوسته نفس بکش؛ نفس را حبس نکن.",errors="تاب دادن تنه، بالا انداختن شانه، حرکت دادن آرنج و فشار ناگهانی.",alternative="خم‌کردن آرنج با مقاومت دست مخالف؛ شدت را تدریجی تنظیم کن."),
  Exercise("پلانک","3","30–45 ثانیه",muscles="عضلات عمقی شکم، راست‌کننده‌های ستون فقرات و شانه",level="مبتدی",setup="ساعدها زیر شانه و پنجه پا روی زمین؛ بدن در خط مستقیم.",steps="۱) شکم و باسن را منقبض کن. ۲) لگن را هم‌سطح نگه دار. ۳) با تنفس طبیعی وضعیت را حفظ کن.",breathing="تنفس آرام و پیوسته؛ حبس نفس ممنوع.",errors="افتادن لگن، بالا بردن بیش از حد باسن و حبس نفس.",alternative="پلانک روی زانو یا با تکیه ساعد روی سطح بلند.")
 ),
 "روز دوم · پا و میان‌تنه" to listOf(
  Exercise("اسکوات","4","12–20",muscles="چهارسر ران، باسن و میان‌تنه",level="مبتدی",setup="پاها تقریباً به عرض شانه و پنجه‌ها کمی رو به بیرون.",steps="۱) لگن را عقب و پایین ببر. ۲) زانوها هم‌جهت پنجه‌ها حرکت کنند. ۳) تا دامنه بدون درد پایین برو و از تمام کف پا بلند شو.",breathing="پایین رفتن دم؛ بالا آمدن بازدم.",errors="بلند شدن پاشنه، جمع شدن زانوها به داخل و گرد شدن کنترل‌نشده کمر.",alternative="نشستن و بلند شدن از صندلی محکم یا اسکوات نیمه."),
  Exercise("لانج معکوس","3","10 هر پا",muscles="چهارسر ران، باسن و تثبیت‌کننده‌های لگن",level="مبتدی تا متوسط",setup="صاف بایست و پاها به عرض لگن باشند؛ در صورت نیاز کنار دیوار بایست.",steps="۱) یک پا را عقب بگذار. ۲) هر دو زانو را خم کن و تنه را متعادل نگه دار. ۳) با پای جلو به حالت شروع برگرد و سمت را عوض کن.",breathing="پایین رفتن دم؛ برگشت بازدم.",errors="قدم خیلی باریک، افتادن تنه، چرخش لگن و بی‌ثباتی زانوی جلو.",alternative="اسپلیت اسکوات با گرفتن تکیه‌گاه یا لانج با دامنه کوتاه."),
  Exercise("پل باسن","3","15–20",muscles="باسن، همسترینگ و عضلات تثبیت‌کننده تنه",level="مبتدی",setup="به پشت بخواب، زانوها خم و کف پا نزدیک باسن روی زمین.",steps="۱) شکم را ملایم سفت کن. ۲) پاشنه‌ها را فشار بده و لگن را بالا بیاور. ۳) بالای حرکت باسن را منقبض کن و آرام پایین بیا.",breathing="بالا آمدن بازدم؛ پایین رفتن دم.",errors="بیش‌ازحد قوس دادن کمر، فشار از پنجه‌ها و بالا بردن سریع لگن.",alternative="پل باسن با دامنه کوتاه‌تر؛ بعداً نوع تک‌پا در صورت تسلط."),
  Exercise("ساق پا ایستاده","4","15–25",muscles="دوقلو و نعلی ساق",level="مبتدی",setup="صاف بایست و برای تعادل به دیوار تکیه بده.",steps="۱) پاشنه‌ها را آرام بالا ببر. ۲) یک مکث کوتاه در بالا داشته باش. ۳) پاشنه را کنترل‌شده پایین بیاور.",breathing="هنگام بالا رفتن بازدم؛ پایین آمدن دم.",errors="جهش و ضربه، دامنه کوتاه و انتقال وزن به لبه بیرونی پا.",alternative="ساق پا نشسته یا اجرای تک‌پا با تکیه‌گاه."),
  Exercise("ددباگ","3","10 هر سمت",muscles="عضلات عمقی شکم و تثبیت‌کننده‌های ستون فقرات",level="مبتدی",setup="به پشت بخواب؛ دست‌ها بالا، زانوها و لگن حدود ۹۰ درجه.",steps="۱) کمر را در وضعیت طبیعی و کنترل‌شده نگه دار. ۲) دست و پای مخالف را آهسته دور کن. ۳) پیش از جدا شدن کمر از کنترل، برگرد و سمت را عوض کن.",breathing="با دور شدن دست و پا بازدم؛ برگشت دم.",errors="تند انجام دادن، قوس زیاد کمر و پایین بردن اندام بیش از توان کنترل.",alternative="فقط حرکت پا یا فقط حرکت دست؛ سپس ترکیب مخالف.")
 ),
 "روز سوم · شانه و کل بدن" to listOf(
  Exercise("پایک پوش‌آپ","3","6–12",muscles="شانه، پشت‌بازو و بخش بالایی سینه",level="متوسط",setup="از وضعیت V وارونه شروع کن؛ باسن بالا و دست‌ها کمی بازتر از شانه.",steps="۱) سر را بین دست‌ها و رو به جلو-پایین هدایت کن. ۲) آرنج‌ها را کنترل‌شده خم کن. ۳) زمین را فشار بده و به وضعیت شروع برگرد.",breathing="پایین رفتن دم؛ فشار و بالا آمدن بازدم.",errors="تبدیل حرکت به شنا معمولی، باز شدن زیاد آرنج و فشار دردناک روی گردن.",alternative="پایک پوش‌آپ با دست روی سطح بلند یا دامنه کوتاه."),
  Exercise("شنا معمولی با مکث","3","8–12",muscles="سینه، پشت‌بازو، جلوی شانه و میان‌تنه",level="متوسط",setup="وضعیت شنا؛ بدن صاف و شکم منقبض.",steps="۱) سه ثانیه پایین برو. ۲) یک ثانیه نزدیک پایین مکث کن. ۳) با کنترل بالا بیا.",breathing="پایین رفتن دم؛ هنگام بالا آمدن بازدم.",errors="شل شدن بدن در مکث، افتادن لگن و رها کردن ناگهانی بدن.",alternative="شنا معمولی با مکث کوتاه‌تر یا شنا روی زانو."),
  Exercise("اسکوات مکث‌دار","3","12–15",muscles="چهارسر ران، باسن و میان‌تنه",level="مبتدی تا متوسط",setup="پاها به عرض شانه؛ پنجه‌ها کمی بیرون.",steps="۱) کنترل‌شده پایین برو. ۲) در پایین‌ترین دامنه قابل‌کنترل ۲ ثانیه مکث کن. ۳) با فشار تمام کف پا بلند شو.",breathing="پایین رفتن دم؛ بالا آمدن بازدم.",errors="جمع شدن زانوها، بلند شدن پاشنه و افتادن تنه.",alternative="اسکوات معمولی یا نشستن و بلند شدن از صندلی."),
  Exercise("سوپرمن","3","12–15",muscles="راست‌کننده‌های ستون فقرات، باسن و پشت شانه",level="مبتدی",setup="روی شکم بخواب، دست‌ها جلو و گردن در امتداد ستون فقرات.",steps="۱) دست‌ها و پاها را کمی از زمین جدا کن. ۲) بدون فشار به کمر مکث کوتاه کن. ۳) آرام پایین بیاور.",breathing="هنگام بلند کردن بازدم؛ پایین آوردن دم.",errors="بالا بردن بیش‌ازحد اندام‌ها، فشار به گردن و نگه داشتن طولانی با درد کمر.",alternative="بالا بردن فقط دست‌ها یا فقط پاها؛ یا حرکت bird-dog."),
  Exercise("ساید پلانک","3","20–30 ثانیه هر سمت",muscles="مورب شکمی، تثبیت‌کننده‌های لگن و شانه",level="مبتدی تا متوسط",setup="روی پهلو؛ آرنج زیر شانه و پاها روی هم یا یکی جلوتر.",steps="۱) لگن را از زمین بلند کن. ۲) شانه، لگن و پاها را در یک خط نگه دار. ۳) تنفس طبیعی داشته باش و سمت را عوض کن.",breathing="آرام و پیوسته نفس بکش.",errors="افتادن لگن، چرخیدن تنه و قرار گرفتن آرنج دور از شانه.",alternative="ساید پلانک با زانوهای خم و تکیه روی زانو.")
 )
)

class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { MyPhysiqueApp() } }
}

@Composable
fun MyPhysiqueApp() {
 val context = LocalContext.current
 val prefs = remember { context.getSharedPreferences("my_physique", 0) }
 var tab by remember { mutableIntStateOf(6) }
 var selectedBook by remember { mutableStateOf<BookItem?>(null) }
 var bookPages by remember { mutableStateOf(prefs.getString("book_pages_today", "20") ?: "20") }
 var examTarget by remember { mutableStateOf(prefs.getString("exam_target", "کانون وکلای دادگستری") ?: "کانون وکلای دادگستری") }
 var studyWeek by remember { mutableIntStateOf(prefs.getInt("study_week", 1).coerceIn(1, studyWeeks.size)) }
 var studyDone by remember { mutableStateOf(prefs.getStringSet("study_done", emptySet())?.toSet() ?: emptySet()) }
 var bookProgress by remember { mutableStateOf("0") }
 val dateKey = remember { val cal=Calendar.getInstance(); "${cal.get(Calendar.YEAR)}_${cal.get(Calendar.DAY_OF_YEAR)}" }
 var routineDone by remember { mutableStateOf(prefs.getStringSet("routine_done_$dateKey", emptySet())?.toSet() ?: emptySet()) }
 val today = remember { Calendar.getInstance().get(Calendar.DAY_OF_WEEK) }
 val scheduledDay = when (today) {
  Calendar.SATURDAY -> 0
  Calendar.MONDAY -> 1
  Calendar.WEDNESDAY -> 2
  else -> -1
 }
 val nextPlanDay = when (today) {
  Calendar.SUNDAY -> 1
  Calendar.TUESDAY -> 2
  else -> 0
 }
 var day by remember { mutableIntStateOf(scheduledDay) }
 var sessionActive by remember { mutableStateOf(prefs.getBoolean("session_active", false)) }
 var sessionStage by remember { mutableIntStateOf(prefs.getInt("session_stage", 0)) }
 var sessionIndex by remember { mutableIntStateOf(prefs.getInt("session_index", 0)) }
 var exerciseIndex by remember { mutableIntStateOf(prefs.getInt("exercise_index", 0)) }
 var setIndex by remember { mutableIntStateOf(prefs.getInt("set_index", 1)) }
 var sessionSeconds by remember { mutableIntStateOf(prefs.getInt("session_seconds", 0)) }
 var sessionRunning by remember { mutableStateOf(false) }
 var sessionResting by remember { mutableStateOf(false) }
 var checked by remember { mutableStateOf(prefs.getStringSet("checked", emptySet())?.toSet() ?: emptySet()) }
 var seconds by remember { mutableIntStateOf(0) }
 var running by remember { mutableStateOf(false) }
 var selectedExercise by remember { mutableStateOf<Exercise?>(null) }
 var weight by remember { mutableStateOf(prefs.getString("weight", "") ?: "") }
 var arm by remember { mutableStateOf(prefs.getString("arm", "") ?: "") }
 var chest by remember { mutableStateOf(prefs.getString("chest", "") ?: "") }
 var waist by remember { mutableStateOf(prefs.getString("waist", "") ?: "") }
 var goalWeight by remember { mutableStateOf(prefs.getString("goal_weight", "70") ?: "70") }
 var weeklyHistory by remember { mutableStateOf(prefs.getStringSet("weekly_history", emptySet())?.toSet() ?: emptySet()) }

 LaunchedEffect(sessionRunning, sessionSeconds) {
  if (sessionRunning && sessionSeconds > 0) { delay(1000); sessionSeconds -= 1 }
  else if (sessionSeconds == 0) { sessionRunning = false; if(sessionResting) sessionResting=false }
 }
 LaunchedEffect(sessionActive, sessionStage, sessionIndex, exerciseIndex, setIndex, sessionSeconds) {
  prefs.edit()
   .putBoolean("session_active", sessionActive)
   .putInt("session_stage", sessionStage)
   .putInt("session_index", sessionIndex)
   .putInt("exercise_index", exerciseIndex)
   .putInt("set_index", setIndex)
   .putInt("session_seconds", sessionSeconds)
   .apply()
 }

 LaunchedEffect(running, seconds) {
  if (running && seconds > 0) { delay(1000); seconds -= 1 } else if (seconds == 0) running = false
 }
 MaterialTheme(colorScheme = darkColorScheme(primary=Green, background=Background, surface=SurfaceDark, onBackground=Color.White, onSurface=Color.White)) {
  Scaffold(containerColor=Background, bottomBar={
   NavigationBar(containerColor=Color(0xFF0D1510), contentColor=Color.White) {
    NavigationBarItem(selected=tab==6,onClick={tab=6},icon={Icon(Icons.Default.Home,null)},label={Text("خانه")},colors=NavigationBarItemDefaults.colors(selectedIconColor=Green,selectedTextColor=Green,indicatorColor=Color(0xFF203322)))
    NavigationBarItem(selected=tab==2,onClick={tab=2},icon={Icon(Icons.Default.ShowChart,null)},label={Text("پیشرفت")},colors=NavigationBarItemDefaults.colors(selectedIconColor=Green,selectedTextColor=Green,indicatorColor=Color(0xFF203322)))
    NavigationBarItem(selected=tab==0,onClick={tab=0},icon={Icon(Icons.Default.FitnessCenter,null)},label={Text("تمرین")},colors=NavigationBarItemDefaults.colors(selectedIconColor=Green,selectedTextColor=Green,indicatorColor=Color(0xFF203322)))
    NavigationBarItem(selected=tab==5,onClick={tab=5},icon={Icon(Icons.Default.MenuBook,null)},label={Text("مطالعه")},colors=NavigationBarItemDefaults.colors(selectedIconColor=Green,selectedTextColor=Green,indicatorColor=Color(0xFF203322)))
   }
  }) { padding ->
   Column(Modifier.fillMaxSize().padding(padding).padding(horizontal=18.dp)) {
    Spacer(Modifier.height(18.dp))
    Text("AURA",color=Green,fontSize=15.sp,fontWeight=FontWeight.ExtraBold,letterSpacing=4.sp)
    Text(when(tab){0->"تمرین امروز";1->"زمان استراحت";2->"پیشرفت بدن";3->"برنامه روزانه";4->"تغذیه و برنامه غذایی";5->"کتابخانه و مطالعه";else->"داشبورد روزانه"},fontSize=27.sp,fontWeight=FontWeight.Bold)
    Spacer(Modifier.height(16.dp))
    when(tab) {
     6 -> {
      val currentWeight = weight.ifBlank { "۶۰" }
      val doneCount = routineDone.size
      Card(colors=CardDefaults.cardColors(containerColor=SurfaceDark),shape=RoundedCornerShape(20.dp)) {
       Column(Modifier.fillMaxWidth().padding(18.dp),verticalArrangement=Arrangement.spacedBy(10.dp)) {
        Text("سلام! به AURA خوش اومدی",color=Color.White,fontSize=20.sp,fontWeight=FontWeight.Bold)
        Text("هر روز یک قدم به نسخه قوی‌تر خودت نزدیک‌تر شو.",color=Muted,fontSize=13.sp)
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(10.dp)) {
         Column(Modifier.weight(1f)) { Text("وزن فعلی",color=Muted,fontSize=12.sp); Text("${currentWeight} kg",color=Green,fontSize=22.sp,fontWeight=FontWeight.Bold) }
         Column(Modifier.weight(1f)) { Text("هدف وزنی",color=Muted,fontSize=12.sp); Text("${goalWeight} kg",color=Color.White,fontSize=22.sp,fontWeight=FontWeight.Bold) }
        }
        LinearProgressIndicator(progress={if(weight.toFloatOrNull()!=null && goalWeight.toFloatOrNull()!=null && goalWeight.toFloat()>0f) (weight.toFloat()/goalWeight.toFloat()).coerceIn(0f,1f) else 0f},modifier=Modifier.fillMaxWidth(),color=Green,trackColor=Color(0xFF29342B))
       }
      }
      Text("برنامه امروز",color=Color.White,fontSize=19.sp,fontWeight=FontWeight.Bold)
      Card(colors=CardDefaults.cardColors(containerColor=SurfaceRaised),shape=RoundedCornerShape(18.dp)) {
       Row(Modifier.fillMaxWidth().padding(14.dp),verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(12.dp)) {
        Icon(Icons.Default.FitnessCenter,null,tint=Green,modifier=Modifier.size(34.dp))
        Column(Modifier.weight(1f)) { Text(if(scheduledDay>=0) "جلسه تمرینی امروز" else "ریکاوری و فعالیت سبک",color=Color.White,fontWeight=FontWeight.Bold); Text(if(scheduledDay>=0) "تمرین ${plans[scheduledDay].first}" else "کشش سبک و پیاده‌روی",color=Muted,fontSize=12.sp) }
        Button(onClick={tab=0},colors=ButtonDefaults.buttonColors(containerColor=Green,contentColor=Color(0xFF071007))) { Text("شروع") }
       }
      }
      Row(horizontalArrangement=Arrangement.spacedBy(10.dp)) {
       Card(onClick={tab=3},modifier=Modifier.weight(1f),colors=CardDefaults.cardColors(containerColor=SurfaceRaised),shape=RoundedCornerShape(16.dp)) {
        Column(Modifier.padding(14.dp),verticalArrangement=Arrangement.spacedBy(6.dp)) { Icon(Icons.Default.CalendarMonth,null,tint=Green); Text("روتین روزانه",fontWeight=FontWeight.Bold); Text("${doneCount} فعالیت انجام‌شده",color=Muted,fontSize=11.sp) }
       }
       Card(onClick={tab=4},modifier=Modifier.weight(1f),colors=CardDefaults.cardColors(containerColor=SurfaceRaised),shape=RoundedCornerShape(16.dp)) {
        Column(Modifier.padding(14.dp),verticalArrangement=Arrangement.spacedBy(6.dp)) { Icon(Icons.Default.Restaurant,null,tint=Green); Text("تغذیه",fontWeight=FontWeight.Bold); Text("برنامه غذایی اقتصادی",color=Muted,fontSize=11.sp) }
       }
      }
      Card(colors=CardDefaults.cardColors(containerColor=SurfaceDark),shape=RoundedCornerShape(18.dp),modifier=Modifier.fillMaxWidth()) {
       Column(Modifier.padding(14.dp),verticalArrangement=Arrangement.spacedBy(8.dp)) {
        Row(verticalAlignment=Alignment.CenterVertically) { Icon(Icons.Default.MenuBook,null,tint=Green); Spacer(Modifier.width(8.dp)); Text("مطالعه روزانه",fontWeight=FontWeight.Bold,color=Color.White) }
        Text("مطالعه کوتاه و پیوسته، بهتر از برنامه سنگین و ناپایدار است.",color=Muted,fontSize=12.sp)
        OutlinedButton(onClick={tab=5},modifier=Modifier.fillMaxWidth()) { Text("رفتن به کتابخانه") }
       }
      }
      Text("پیشرفتت را ثبت کن",color=Color.White,fontWeight=FontWeight.Bold,fontSize=18.sp)
      Button(onClick={tab=2},modifier=Modifier.fillMaxWidth(),colors=ButtonDefaults.buttonColors(containerColor=Green,contentColor=Color(0xFF071007))) { Icon(Icons.Default.ShowChart,null); Spacer(Modifier.width(8.dp)); Text("مشاهده پیشرفت بدن") }
     }
     0 -> {
      if(sessionActive) {
       val exercises = plans[day].second
       Card(colors=CardDefaults.cardColors(containerColor=SurfaceDark),shape=RoundedCornerShape(18.dp)) {
        Column(Modifier.fillMaxWidth().padding(18.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {
         Text("اجرای هدایت‌شده تمرین",color=Green,fontWeight=FontWeight.Bold)
         when(sessionStage) {
          0 -> {
           val warmups=listOf("راه رفتن درجا" to 60,"چرخش شانه و دست‌ها" to 45,"چرخش تنه و لگن" to 45,"اسکوات سبک" to 60,"شنا روی دیوار و آماده‌سازی مچ" to 60)
           Text("مرحله ۱ از ۳ · گرم‌کردن",fontSize=20.sp,fontWeight=FontWeight.Bold)
           Text("حرکت ${sessionIndex+1} از ${warmups.size}",color=Muted)
           Text(warmups[sessionIndex].first,fontSize=19.sp,color=Green,fontWeight=FontWeight.SemiBold)
           Text("این حرکت را آرام و کنترل‌شده انجام بده.",color=Muted)
           Text("%02d:%02d".format(sessionSeconds/60,sessionSeconds%60),fontSize=44.sp,fontWeight=FontWeight.Bold)
           Button(onClick={if(sessionSeconds==0)sessionSeconds=warmups[sessionIndex].second;sessionRunning=!sessionRunning}) { Text(if(sessionRunning)"توقف" else if(sessionSeconds>0)"ادامه" else "شروع زمان‌سنج") }
           OutlinedButton(onClick={sessionRunning=false;sessionSeconds=0;if(sessionIndex<warmups.lastIndex)sessionIndex++ else {sessionStage=1;sessionIndex=0}}) { Text("حرکت بعدی") }
          }
          1 -> {
           val ex=exercises[exerciseIndex]
           Text("مرحله ۲ از ۳ · تمرین اصلی",fontSize=20.sp,fontWeight=FontWeight.Bold)
           Text("حرکت ${exerciseIndex+1} از ${exercises.size}",color=Muted)
           Text(ex.name,fontSize=21.sp,color=Green,fontWeight=FontWeight.Bold)
           Text("ست $setIndex از ${ex.sets} · هدف: ${ex.reps}",fontSize=17.sp)
           Text("برای حرکات تکراری، تعداد تکرار را خودت بشمار؛ برای حرکات زمان‌دار از زمان‌سنج استفاده کن.",color=Muted,fontSize=12.sp)
           if(sessionResting) {
            Text("زمان استراحت",color=Green,fontWeight=FontWeight.Bold)
            Text("%02d:%02d".format(sessionSeconds/60,sessionSeconds%60),fontSize=40.sp,fontWeight=FontWeight.Bold)
            OutlinedButton(onClick={sessionRunning=false;sessionSeconds=0;sessionResting=false}) { Text("پایان استراحت") }
           } else if(ex.reps.contains("ثانیه")) {
            Text("%02d:%02d".format(sessionSeconds/60,sessionSeconds%60),fontSize=40.sp,fontWeight=FontWeight.Bold)
            Button(onClick={if(sessionSeconds==0)sessionSeconds=ex.reps.substringBefore(" ").substringBefore("–").toIntOrNull() ?: 30;sessionRunning=!sessionRunning}) { Text(if(sessionRunning)"توقف زمان‌سنج" else if(sessionSeconds>0)"ادامه زمان‌سنج" else "شروع ست") }
            Button(enabled=sessionSeconds==0 && !sessionRunning,onClick={if(setIndex<ex.sets.toIntOrNull()!!){setIndex++;sessionSeconds=60;sessionResting=true;sessionRunning=true}else{exerciseIndex++;setIndex=1;if(exerciseIndex>=exercises.size)sessionStage=2}}) { Text("ثبت پایان ست") }
           } else {
            Button(onClick={if(setIndex<ex.sets.toIntOrNull()!!){setIndex++;sessionSeconds=60;sessionResting=true;sessionRunning=true}else{exerciseIndex++;setIndex=1;if(exerciseIndex>=exercises.size)sessionStage=2}}) { Text("ست انجام شد؛ بعدی") }
           }
           TextButton(onClick={selectedExercise=ex}) { Text("آموزش اجرای حرکت") }
          }
          2 -> {
           val cooldown=listOf("راه رفتن آرام و کاهش ضربان" to 60,"کشش سینه و جلوی شانه" to 30,"کشش پشت بازو" to 30,"کشش جلوی ران" to 30,"تنفس آرام" to 60)
           Text("مرحله ۳ از ۳ · سردکردن",fontSize=20.sp,fontWeight=FontWeight.Bold)
           Text("حرکت ${sessionIndex+1} از ${cooldown.size}",color=Muted)
           Text(cooldown[sessionIndex].first,fontSize=19.sp,color=Green,fontWeight=FontWeight.SemiBold)
           Text("%02d:%02d".format(sessionSeconds/60,sessionSeconds%60),fontSize=44.sp,fontWeight=FontWeight.Bold)
           Button(onClick={if(sessionSeconds==0)sessionSeconds=cooldown[sessionIndex].second;sessionRunning=!sessionRunning}) { Text(if(sessionRunning)"توقف" else if(sessionSeconds>0)"ادامه" else "شروع زمان‌سنج") }
           OutlinedButton(onClick={sessionRunning=false;sessionSeconds=0;if(sessionIndex<cooldown.lastIndex)sessionIndex++ else sessionStage=3}) { Text("حرکت بعدی") }
          }
          else -> {
           Text("جلسه تمرینی کامل شد",fontSize=22.sp,color=Green,fontWeight=FontWeight.Bold)
           Text("آفرین؛ چند دقیقه آرام باش، آب بنوش و برای ریکاوری تغذیه و خواب کافی داشته باش.",color=Muted)
           Button(onClick={sessionActive=false;sessionStage=0;sessionIndex=0;exerciseIndex=0;setIndex=1;sessionSeconds=0;sessionRunning=false;sessionResting=false}) { Text("بازگشت به برنامه") }
          }
         }
        }
       }
       TextButton(onClick={sessionActive=false;sessionRunning=false;sessionSeconds=0;sessionResting=false}) { Text("خروج از اجرای تمرین") }
      } else {
       Text("تقویم هفتگی تمرین",color=Muted,fontSize=13.sp)
       Spacer(Modifier.height(8.dp))
       Row(horizontalArrangement=Arrangement.spacedBy(6.dp)) {
        listOf("شنبه","دوشنبه","چهارشنبه").forEachIndexed { index,label ->
         FilterChip(selected=day==index,onClick={day=index},label={Text(label,fontSize=12.sp)})
        }
       }
       Spacer(Modifier.height(10.dp))
       if(day<0) {
        Card(colors=CardDefaults.cardColors(containerColor=SurfaceDark),shape=RoundedCornerShape(18.dp)) {
         Column(Modifier.fillMaxWidth().padding(20.dp),verticalArrangement=Arrangement.spacedBy(8.dp)) {
          Icon(Icons.Default.SelfImprovement,contentDescription=null,tint=Green)
          Text("امروز روز ریکاوریه",fontSize=20.sp,fontWeight=FontWeight.Bold)
          Text("امروز تمرین مقاومتی برنامه‌ریزی نشده؛ پیاده‌روی سبک و ریکاوری کافی داشته باش.",color=Muted,fontSize=13.sp)
          Text("جلسه بعدی: "+when(nextPlanDay){1->"دوشنبه · پا و میان‌تنه";2->"چهارشنبه · شانه و کل بدن";else->"شنبه · سینه و بازو"},color=Green,fontWeight=FontWeight.SemiBold)
          Button(onClick={day=nextPlanDay}) { Text("مشاهده جلسه بعدی") }
         }
        }
       } else {
        Text(when(day){0->"شنبه · سینه و بازو";1->"دوشنبه · پا و میان‌تنه";else->"چهارشنبه · شانه و کل بدن"},color=Green,fontWeight=FontWeight.SemiBold,fontSize=18.sp)
        Button(onClick={sessionActive=true;sessionStage=0;sessionIndex=0;exerciseIndex=0;setIndex=1;sessionSeconds=0;sessionRunning=false;sessionResting=false},modifier=Modifier.fillMaxWidth()) { Text("شروع اجرای هدایت‌شده تمرین") }
        Text("اپ از گرم‌کردن تا تمرین اصلی و سردکردن، مرحله‌به‌مرحله راهنمایی‌ات می‌کند.",color=Muted,fontSize=12.sp)
        LazyColumn(verticalArrangement=Arrangement.spacedBy(9.dp)) {
         items(plans[day].second) { exercise ->
          val key="$day:${exercise.name}"
          Card(onClick={selectedExercise=exercise},colors=CardDefaults.cardColors(containerColor=SurfaceDark),shape=RoundedCornerShape(16.dp)) {
           Row(Modifier.fillMaxWidth().padding(13.dp),verticalAlignment=Alignment.CenterVertically) {
            Checkbox(checked=key in checked,onCheckedChange={value->checked=if(value)checked+key else checked-key;prefs.edit().putStringSet("checked",checked).apply()})
            Column(Modifier.weight(1f)) {
             Text(exercise.name,fontWeight=FontWeight.SemiBold)
             Text("${exercise.sets} ست · ${exercise.reps}",color=Green,fontSize=12.sp)
             Text("آموزش و نکات اجرا ←",color=Muted,fontSize=11.sp)
            }
            Icon(Icons.Default.Info,contentDescription="جزئیات حرکت",tint=Green)
           }
          }
         }
        }
       }
      }
     }
     1 -> {
      Spacer(Modifier.height(30.dp))
      Card(colors=CardDefaults.cardColors(containerColor=SurfaceDark),shape=RoundedCornerShape(22.dp)) {
       Column(Modifier.fillMaxWidth().padding(24.dp),horizontalAlignment=Alignment.CenterHorizontally) {
        Text("زمان باقی‌مانده",color=Muted)
        Text("%02d:%02d".format(seconds/60,seconds%60),fontSize=54.sp,fontWeight=FontWeight.Bold,color=Green)
        Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) { listOf(30,60,90,120).forEach { value -> OutlinedButton(onClick={seconds=value;running=false}) { Text("${value}s") } } }
        Spacer(Modifier.height(12.dp))
        Button(onClick={if(seconds==0) seconds=60;running=!running}) { Text(if(running) "توقف" else "شروع") }
        TextButton(onClick={running=false;seconds=0}) { Text("بازنشانی") }
       }
      }
     }
     2 -> {
      val currentWeight = weight.replace(",",".").toFloatOrNull()
      val targetWeight = goalWeight.replace(",",".").toFloatOrNull()
      val startWeight = 60f
      val progress = if(currentWeight!=null && targetWeight!=null && targetWeight>startWeight) ((currentWeight-startWeight)/(targetWeight-startWeight)).coerceIn(0f,1f) else 0f
      Card(colors=CardDefaults.cardColors(containerColor=SurfaceDark),shape=RoundedCornerShape(20.dp)) {
       Column(Modifier.fillMaxWidth().padding(16.dp),verticalArrangement=Arrangement.spacedBy(9.dp)) {
        Text("مسیر رسیدن به هدف",color=Green,fontSize=18.sp,fontWeight=FontWeight.Bold)
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween,verticalAlignment=Alignment.CenterVertically) {
         Column { Text("وزن فعلی",color=Muted,fontSize=11.sp);Text(currentWeight?.let{"%.1f kg".format(it)} ?: "ثبت نشده",fontSize=21.sp,fontWeight=FontWeight.Bold) }
         Column(horizontalAlignment=Alignment.End) { Text("هدف وزنی",color=Muted,fontSize=11.sp);Text(targetWeight?.let{"%.1f kg".format(it)} ?: "—",fontSize=21.sp,fontWeight=FontWeight.Bold,color=Green) }
        }
        LinearProgressIndicator(progress={progress},modifier=Modifier.fillMaxWidth().height(9.dp),color=Green,trackColor=Color(0xFF354238))
        Text("\${(progress*100).toInt()}٪ از مسیر وزنی ثبت‌شده · مبنا: ۶۰ کیلوگرم",color=Muted,fontSize=11.sp)
        Text("این درصد فقط فاصله وزنی را نشان می‌دهد، نه درصد عضله‌سازی یا کیفیت ترکیب بدن.",color=Muted,fontSize=11.sp)
       }
      }
      Text("هدف وزنی خودت را تنظیم کن",color=Green,fontWeight=FontWeight.Bold)
      MetricField("وزن هدف (کیلوگرم)",goalWeight) { goalWeight=it;prefs.edit().putString("goal_weight",it).apply() }
      Text("اندازه‌گیری هفتگی",color=Green,fontSize=18.sp,fontWeight=FontWeight.Bold)
      Text("هر هفته در شرایط مشابه اندازه بگیر: صبح، پس از سرویس بهداشتی و پیش از غذا. برای دورها متر را در محل ثابت نگه دار.",color=Muted,fontSize=12.sp)
      MetricField("وزن (کیلوگرم)",weight) { weight=it;prefs.edit().putString("weight",it).apply() }
      MetricField("دور بازو (سانتی‌متر)",arm) { arm=it;prefs.edit().putString("arm",it).apply() }
      MetricField("دور سینه (سانتی‌متر)",chest) { chest=it;prefs.edit().putString("chest",it).apply() }
      MetricField("دور کمر (سانتی‌متر)",waist) { waist=it;prefs.edit().putString("waist",it).apply() }
      Button(onClick={
       if(weight.isNotBlank()) {
        val snapshot="$dateKey|$weight|$arm|$chest|$waist"
        weeklyHistory=weeklyHistory.filterNot{it.substringBefore("|")==dateKey}.toSet()+snapshot
        prefs.edit().putStringSet("weekly_history",weeklyHistory).apply()
       }
      },modifier=Modifier.fillMaxWidth(),enabled=weight.replace(",",".").toFloatOrNull()!=null) { Text("ثبت گزارش این هفته") }
      Text("سوابق ثبت‌شده",color=Green,fontSize=18.sp,fontWeight=FontWeight.Bold)
      if(weeklyHistory.isEmpty()) {
       Text("هنوز گزارشی ثبت نکردی. بعد از اولین ثبت هفتگی، روند تغییرات اینجا نمایش داده می‌شود.",color=Muted,fontSize=12.sp)
      } else {
       weeklyHistory.sortedByDescending{it.substringBefore("|")}.take(12).forEach { row ->
        val parts=row.split("|")
        if(parts.size>=5) Card(colors=CardDefaults.cardColors(containerColor=SurfaceDark),shape=RoundedCornerShape(12.dp)) {
         Column(Modifier.fillMaxWidth().padding(11.dp),verticalArrangement=Arrangement.spacedBy(3.dp)) {
          Text("هفته \${parts[0]}",color=Green,fontWeight=FontWeight.Bold)
          Text("وزن: \${parts[1]} kg  ·  بازو: \${parts[2].ifBlank{"—"}} cm  ·  سینه: \${parts[3].ifBlank{"—"}} cm  ·  کمر: \${parts[4].ifBlank{"—"}} cm",color=Color.White,fontSize=11.sp)
         }
        }
       }
      }
      Spacer(Modifier.height(8.dp))
      Text("اندازه‌ها و سوابق روی همین دستگاه ذخیره می‌شوند؛ حذف داده‌های اپ یا حذف برنامه می‌تواند آن‌ها را پاک کند.",color=Muted,fontSize=12.sp)
     }
     3 -> {
      val routineDay = when(today) {
       Calendar.SATURDAY -> "شنبه"
       Calendar.SUNDAY -> "یکشنبه"
       Calendar.MONDAY -> "دوشنبه"
       Calendar.TUESDAY -> "سه‌شنبه"
       Calendar.WEDNESDAY -> "چهارشنبه"
       Calendar.THURSDAY -> "پنجشنبه"
       else -> "جمعه"
      }
      val workoutToday = today==Calendar.SATURDAY || today==Calendar.MONDAY || today==Calendar.WEDNESDAY
      val blocks = listOf(
       RoutineBlock("۰۳:۰۰ تا ۱۱:۰۰","خواب و ریکاوری","۸ ساعت خواب؛ ساعت خواب و بیداری را تا حد ممکن ثابت نگه دار."),
       RoutineBlock("۱۱:۰۰ تا ۱۱:۳۰","صبحانه","یک وعده کامل با پروتئین و کربوهیدرات."),
       RoutineBlock("۱۱:۳۰ تا ۱۲:۰۰","آماده‌شدن و کارهای شخصی","آب خوردن و آماده‌سازی برای تمرین."),
       RoutineBlock("۱۲:۰۰ تا ۱۳:۰۰",if(workoutToday) "تمرین قدرتی" else "ریکاوری و تحرک سبک",if(workoutToday) "جلسه برنامه‌ریزی‌شده امروز را در بخش تمرین اجرا کن." else "پیاده‌روی سبک، کشش ملایم یا استراحت؛ تمرین جبرانی سنگین نگذار."),
       RoutineBlock("۱۳:۰۰ تا ۱۳:۳۰","دوش و ریکاوری","آرام‌سازی و تعویض لباس."),
       RoutineBlock("۱۳:۳۰ تا ۱۴:۱۵","مطالعه آزمون وکالت","۴۵ دقیقه مطالعه آزمون؛ طبق جدول هفتگی بخش مطالعه. از هفته چهارم در صورت پایبندی، دو روز در هفته ۱۵ دقیقه تمرین اضافه کن."),
       RoutineBlock("۱۴:۱۵ تا ۱۴:۴۵","کتاب غیردرسی روز","۲۰ تا ۳۰ دقیقه مطالعه رمان یا کتاب غیرداستانی؛ هدف اولیه روزانه ۲۰ صفحه است."),
       RoutineBlock("۱۴:۴۵ تا ۱۵:۱۵","ناهار","وعده اصلی پیش از شروع شیفت."),
       RoutineBlock("۱۵:۱۵ تا ۱۵:۴۵","انیمه یا فیلم","۳۰ دقیقه زمان تفریح؛ با آلارم تمامش کن."),
       RoutineBlock("۱۵:۴۵ تا ۱۶:۰۰","آماده‌شدن برای کار","آماده‌سازی و شروع به‌موقع شیفت."),
       RoutineBlock("۱۶:۰۰ تا ۱۹:۳۰","کار","بازه کاری ثابت."),
       RoutineBlock("۱۹:۳۰ تا ۲۰:۰۰","وعده غذایی در محل کار","شام یا وعده اصلی دوم؛ ترجیحاً پروتئین‌دار."),
       RoutineBlock("۲۰:۰۰ تا ۲۳:۳۰","کار","ادامه شیفت."),
       RoutineBlock("۲۳:۳۰ تا ۲۳:۵۰","میان‌وعده","میان‌وعده سبک و مغذی."),
       RoutineBlock("۲۳:۵۰ تا ۰۲:۰۰","کار","پایان شیفت کاری."),
       RoutineBlock("۰۲:۰۰ تا ۰۳:۰۰","بازگشت و آماده‌سازی خواب","کاهش نور و صفحه‌نمایش؛ در صورت گرسنگی یک میان‌وعده سبک.")
      )
      Text("روتین روز $routineDay",color=Green,fontSize=19.sp,fontWeight=FontWeight.Bold)
      Text("الگوی پیشنهادی با توجه به شیفت کاری ۱۶ تا ۰۲؛ موارد انجام‌شده برای امروز ذخیره می‌شوند.",color=Muted,fontSize=12.sp)
      Spacer(Modifier.height(8.dp))
      LazyColumn(verticalArrangement=Arrangement.spacedBy(8.dp)) {
       items(blocks) { block ->
        val key = "${block.time}_${block.title}"
        Card(colors=CardDefaults.cardColors(containerColor=SurfaceDark),shape=RoundedCornerShape(14.dp)) {
         Row(Modifier.fillMaxWidth().padding(horizontal=12.dp,vertical=9.dp),verticalAlignment=Alignment.CenterVertically) {
          Checkbox(checked=key in routineDone,onCheckedChange={value ->
           routineDone=if(value) routineDone+key else routineDone-key
           prefs.edit().putStringSet("routine_done_$dateKey",routineDone).apply()
          })
          Column(Modifier.weight(1f),verticalArrangement=Arrangement.spacedBy(3.dp)) {
           Text(block.title,fontWeight=FontWeight.SemiBold,color=if(key in routineDone) Muted else Color.White)
           Text(block.time,color=Green,fontSize=12.sp,fontWeight=FontWeight.Bold)
           if(block.detail.isNotBlank()) Text(block.detail,color=Muted,fontSize=11.sp)
          }
         }
        }
       }
      }
     }
     4 -> {
      Text("اقتصادی، ساده و مناسب افزایش وزن تدریجی",color=Green,fontSize=14.sp,fontWeight=FontWeight.SemiBold)
      Text("اصل برنامه: شام را دو سهم درست کن؛ سهم دوم، ناهار فرداست. غذا را در ظرف دربسته سریع خنک کن و در یخچال بگذار؛ پیش از خوردن کاملاً داغش کن.",color=Muted,fontSize=12.sp)
      Spacer(Modifier.height(8.dp))
      LazyColumn(verticalArrangement=Arrangement.spacedBy(10.dp)) {
       items(weeklyMeals) { meal ->
        Card(colors=CardDefaults.cardColors(containerColor=SurfaceDark),shape=RoundedCornerShape(16.dp)) {
         Column(Modifier.fillMaxWidth().padding(14.dp),verticalArrangement=Arrangement.spacedBy(8.dp)) {
          Text(meal.day,fontSize=18.sp,fontWeight=FontWeight.Bold,color=Green)
          MealLine("صبحانه",meal.breakfast)
          MealLine("ناهار",meal.lunch)
          MealLine("شام",meal.dinner)
          MealLine("میان‌وعده",meal.snack)
         }
        }
       }
       item {
        Card(colors=CardDefaults.cardColors(containerColor=SurfaceDark),shape=RoundedCornerShape(16.dp)) {
         Column(Modifier.fillMaxWidth().padding(14.dp),verticalArrangement=Arrangement.spacedBy(6.dp)) {
          Text("قواعد خرید اقتصادی",color=Green,fontWeight=FontWeight.Bold)
          Text("• پایه خرید: عدس، لوبیا یا نخود، سویا، تخم‌مرغ، سیب‌زمینی، برنج، ماکارونی و نان.",color=Color.White,fontSize=12.sp)
          Text("• مرغ فقط یک وعده در هفته و به مقدار کم؛ اگر گران بود با سویا یا حبوبات جایگزینش کن.",color=Color.White,fontSize=12.sp)
          Text("• حبوبات را خیس کن و چند وعده را یک‌جا بپز؛ میوه و سبزی فصلی بخر.",color=Color.White,fontSize=12.sp)
          Text("• برای افزایش وزن، سهم برنج/نان/سیب‌زمینی را متناسب با اشتها کمی بیشتر کن؛ پروتئین را از تخم‌مرغ، سویا، حبوبات و لبنیات تأمین کن.",color=Color.White,fontSize=12.sp)
          Text("• این الگو قیمت روز یا مقدار دقیق کالری را تضمین نمی‌کند؛ مقدار غذا را با روند وزن و بودجه تنظیم کن.",color=Muted,fontSize=11.sp)
         }
        }
       }
      }
     }
     else -> {
      Text("مطالعه روزانه و آمادگی آزمون وکالت",color=Green,fontSize=16.sp,fontWeight=FontWeight.Bold)
      val todaysBook = starterBooks[(Calendar.getInstance().get(Calendar.DAY_OF_YEAR)-1)%starterBooks.size]
      Card(colors=CardDefaults.cardColors(containerColor=SurfaceDark),shape=RoundedCornerShape(16.dp)) {
       Column(Modifier.fillMaxWidth().padding(14.dp),verticalArrangement=Arrangement.spacedBy(7.dp)) {
        Text("کتاب امروز: ${todaysBook.title}",color=Green,fontSize=19.sp,fontWeight=FontWeight.Bold)
        Text("${todaysBook.author} · ${todaysBook.category} · ${todaysBook.pages}",color=Muted,fontSize=12.sp)
        Text(todaysBook.note,color=Color.White,fontSize=13.sp)
        Text("PDF فقط از ناشر یا منبع قانونی؛ آثار دارای حق نشر را بدون مجوز در اپ توزیع نمی‌کنیم.",color=Muted,fontSize=11.sp)
        Button(onClick={bookProgress=prefs.getString("book_progress_"+todaysBook.title,"0") ?: "0";selectedBook=todaysBook}) { Text("جزئیات و ثبت صفحات") }
       }
      }
      Text("کتاب‌های کوتاه پیشنهادی",fontSize=18.sp,fontWeight=FontWeight.Bold)
      LazyColumn(Modifier.heightIn(max=300.dp),verticalArrangement=Arrangement.spacedBy(6.dp)) {
       items(starterBooks) { book ->
        Card(onClick={bookProgress=prefs.getString("book_progress_"+book.title,"0") ?: "0";selectedBook=book},colors=CardDefaults.cardColors(containerColor=SurfaceDark)) {
         Column(Modifier.fillMaxWidth().padding(10.dp)) {
          Text(book.title,color=Green,fontWeight=FontWeight.Bold)
          Text("${book.author} · ${book.pages}",color=Muted,fontSize=11.sp)
         }
        }
       }
      }
      Text("برنامه هفتگی پایه‌سازی · ۸ هفته اول",fontSize=18.sp,fontWeight=FontWeight.Bold,color=Green)
      Text("با توجه به سطح شروع و شیفت کاری ۱۶ تا ۰۲، برنامه را با ۴۵ دقیقه مطالعه متمرکز در روز شروع می‌کنیم. فعلاً هدف تسلط بر مفاهیم و قانون است، نه سرعت تست‌زنی.",color=Muted,fontSize=12.sp)
      Text("نقشه راه ۳۰ هفته‌ای · برنامه روزبه‌روز",fontSize=18.sp,fontWeight=FontWeight.Bold,color=Green)
      Text("هر هفته روی یک مبحث مشخص تمرکز می‌کنی. شنبه درسنامه، یکشنبه متن قانون، دوشنبه تکمیل مفاهیم، سه‌شنبه مواد و استثناها، چهارشنبه تست آموزشی و پنجشنبه مرور و تحلیل خطا. جمعه استراحت فعال و جبران عقب‌ماندگی است.",color=Muted,fontSize=12.sp)
      Row(verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(8.dp)) {
       OutlinedButton(enabled=studyWeek>1,onClick={studyWeek--;prefs.edit().putInt("study_week",studyWeek).apply()}) { Text("هفته قبل") }
       Text("هفته " + studyWeek + " از 30",color=Green,fontWeight=FontWeight.Bold)
       OutlinedButton(enabled=studyWeek<30,onClick={studyWeek++;prefs.edit().putInt("study_week",studyWeek).apply()}) { Text("هفته بعد") }
      }
      val focus=studyWeeks[studyWeek-1].focus
      val dayNames=listOf("شنبه","یکشنبه","دوشنبه","سه‌شنبه","چهارشنبه","پنجشنبه")
      val dayActions=listOf("درسنامه و فهم مفاهیم پایه","مطالعه متن قانون و استخراج مواد اصلی","تکمیل درسنامه و مقایسه نهادهای مشابه","مطالعه دوباره مواد، قیود، استثناها و مهلت‌ها","۳ تا ۵ تست آموزشی و تحلیل همه گزینه‌ها","مرور فعال، فلش‌کارت و ثبت نقاط ضعف")
      dayNames.forEachIndexed { index,name ->
       val taskKey="w" + studyWeek + "_d" + index
       Card(colors=CardDefaults.cardColors(containerColor=SurfaceDark),shape=RoundedCornerShape(12.dp)) {
        Row(Modifier.fillMaxWidth().padding(9.dp),verticalAlignment=Alignment.CenterVertically) {
         Checkbox(checked=taskKey in studyDone,onCheckedChange={v->
          studyDone=if(v) studyDone+taskKey else studyDone-taskKey
          prefs.edit().putStringSet("study_done",studyDone).apply()
         })
         Column(Modifier.weight(1f),verticalArrangement=Arrangement.spacedBy(3.dp)) {
          Text(name,color=Green,fontWeight=FontWeight.Bold)
          Text(focus,color=Color.White,fontSize=12.sp)
          Text(dayActions[index],color=Muted,fontSize=11.sp)
         }
        }
       }
      }
      val reviewKey="w" + studyWeek + "_review"
      Card(colors=CardDefaults.cardColors(containerColor=SurfaceDark),shape=RoundedCornerShape(12.dp)) {
       Row(Modifier.fillMaxWidth().padding(9.dp),verticalAlignment=Alignment.CenterVertically) {
        Checkbox(checked=reviewKey in studyDone,onCheckedChange={v->
         studyDone=if(v) studyDone+reviewKey else studyDone-reviewKey
         prefs.edit().putStringSet("study_done",studyDone).apply()
        })
        Column(Modifier.weight(1f)) {
         Text("جمعه · مرور و جبران",color=Green,fontWeight=FontWeight.Bold)
         Text("مرور هفتگی، حداقل ۱۰ تست آموزشی، تحلیل پاسخ‌های غلط و جبران مبحث‌های ناتمام.",color=Color.White,fontSize=12.sp)
        }
       }
      }
      val weekDone=(0..5).count { ("w" + studyWeek + "_d" + it) in studyDone } + if(reviewKey in studyDone) 1 else 0
      Text("پیشرفت هفته: " + weekDone + " از ۷ روز",color=Muted,fontSize=12.sp)
      Detail("قالب دقیق ۴۵ دقیقه","۵ دقیقه بازیابی از حافظه بدون نگاه به جزوه؛ ۱۵ دقیقه درسنامه؛ ۱۵ دقیقه مطالعه مواد قانونی مرتبط؛ ۱۰ دقیقه پاسخ به ۳ تا ۵ تست آموزشی و نوشتن علت خطا. در دو هفته اول اگر تست‌ها سخت بود، به‌جای حدس‌زدن، پاسخ تشریحی را تحلیل کن.")
      Detail("قاعده یادگیری","هر مبحث را در همان روز خلاصه یک‌صفحه‌ای نکن؛ فقط نکات اختلافی و استثناها را ثبت کن. مرور همان مبحث در روز بعد، یک هفته بعد و سه هفته بعد انجام شود.")
      Detail("معیار عبور از مرحله پایه","برای هر مبحث باید بتوانی مفهوم را با زبان خودت توضیح بدهی، ماده قانونی مرتبط را پیدا کنی و دست‌کم ۶۰٪ تست‌های آموزشی ساده را درست پاسخ بدهی. اگر نرسیدی، مبحث را تکرار کن؛ صرفاً طبق تقویم جلو نرو.")
      Text("آمادگی آزمون وکالت ۱۴۰۶",fontSize=20.sp,fontWeight=FontWeight.Bold,color=Green)
      Text("نقشه راه مقدماتی است؛ دفترچه رسمی ۱۴۰۶ ملاک نهایی منابع و ضرایب خواهد بود. کانون و مرکز وکلا را نباید یکی فرض کرد.",color=Muted,fontSize=12.sp)
      Row(horizontalArrangement=Arrangement.spacedBy(6.dp)) {
       FilterChip(selected=examTarget=="کانون وکلای دادگستری",onClick={examTarget="کانون وکلای دادگستری";prefs.edit().putString("exam_target",examTarget).apply()},label={Text("کانون")})
       FilterChip(selected=examTarget=="مرکز وکلای قوه قضاییه",onClick={examTarget="مرکز وکلای قوه قضاییه";prefs.edit().putString("exam_target",examTarget).apply()},label={Text("مرکز وکلا")})
      }
      Text("الگوی مطالعه هر نوبت ۷۵ دقیقه: ۱۰ دقیقه بازیابی، ۲۰ دقیقه درسنامه، ۲۰ دقیقه متن قانون، ۲۰ دقیقه تست و ۵ دقیقه ثبت خطا.",color=Color.White,fontSize=12.sp)
      examSubjects.forEach { subject ->
       Card(colors=CardDefaults.cardColors(containerColor=SurfaceDark),shape=RoundedCornerShape(14.dp)) {
        Column(Modifier.fillMaxWidth().padding(12.dp),verticalArrangement=Arrangement.spacedBy(5.dp)) {
         Text(subject.name,color=Green,fontWeight=FontWeight.Bold)
         Text(subject.priority,color=Muted,fontSize=11.sp)
         Detail("سرفصل‌های پیگیری",subject.focus)
         Detail("روش مطالعه",subject.method)
         Detail("کتاب و منبع پیشنهادی",subject.books)
        }
       }
      }
      Detail("مرحله ۱ · پایه‌سازی","۸ تا ۱۰ هفته: حقوق مدنی و آیین دادرسی مدنی؛ درسنامه، مواد قانونی و تست هر مبحث.")
      Detail("مرحله ۲ · تکمیل دروس","۱۰ تا ۱۲ هفته: تجارت، جزا و آیین دادرسی کیفری؛ مرور هفتگی و تست تجمعی.")
      Detail("مرحله ۳ · دروس اختصاصی آزمون","حقوق اساسی و سپس اصول فقه/متون فقه برای کانون یا حقوق ثبت/متون فقه برای مرکز، طبق دفترچه.")
      Detail("مرحله ۴ · جمع‌بندی","۶ هفته پایانی: آزمون جامع زمان‌دار، تحلیل گزینه‌ها، دفترچه خطا و مرور فاصله‌دار.")
      Text("کتاب‌های مرجع، پیشنهاد آموزشی‌اند نه منبع رسمی. منبع رسمی، قوانین و آرای وحدت رویه مندرج در دفترچه همان سال است.",color=Muted,fontSize=12.sp)
     }
    }
   }
  }
  selectedBook?.let { book ->
   AlertDialog(onDismissRequest={selectedBook=null},title={Text(book.title)},text={
    Column(verticalArrangement=Arrangement.spacedBy(8.dp)) {
     Text(book.author);Text(book.category+" · "+book.pages);Text(book.note)
     OutlinedTextField(value=bookProgress,onValueChange={bookProgress=it;prefs.edit().putString("book_progress_"+book.title,it).apply()},label={Text("صفحات خوانده‌شده")},singleLine=true,keyboardOptions=KeyboardOptions(keyboardType=KeyboardType.Number))
     Text("پیشرفت این کتاب روی دستگاه ذخیره می‌شود.",color=Muted,fontSize=11.sp)
     if(book.pdfUrl!=null) Button(onClick={context.startActivity(Intent(Intent.ACTION_VIEW,Uri.parse(book.pdfUrl)))},modifier=Modifier.fillMaxWidth()) { Text("بازکردن فایل PDF کتاب") }
     else Text("برای این عنوان هنوز فایل رایگانِ دارای مجوز پیدا نشده؛ نسخهٔ ترجمه‌شده را از ناشر یا فروشگاه قانونی تهیه کن.",color=Muted,fontSize=11.sp)
    }
   },confirmButton={TextButton(onClick={selectedBook=null}){Text("ذخیره و بستن")}})
  }
  selectedExercise?.let { exercise ->
   AlertDialog(
    onDismissRequest={selectedExercise=null},
    title={Text(exercise.name,fontWeight=FontWeight.Bold)},
    text={
     Column(Modifier.heightIn(max=480.dp)) {
      LazyColumn(verticalArrangement=Arrangement.spacedBy(10.dp)) {
       item { Detail("عضلات هدف",exercise.muscles) }
       item { Detail("سطح",exercise.level) }
       item { Detail("وضعیت شروع",exercise.setup) }
       item { Detail("روش اجرا",exercise.steps) }
       item { Detail("تنفس",exercise.breathing) }
       item { Detail("اشتباهات رایج",exercise.errors) }
       item { Detail("جایگزین ساده‌تر / تغییر حرکت",exercise.alternative) }
       item { Text("نمای کلی حرکت",color=Green,fontWeight=FontWeight.Bold) }
       item { Text("وضعیت شروع  →  اجرای کنترل‌شده  →  بازگشت آرام",color=Muted) }
      }
     }
    },
    confirmButton={
     TextButton(onClick={
      val query=Uri.encode("${exercise.name} exercise proper form tutorial")
      context.startActivity(Intent(Intent.ACTION_VIEW,Uri.parse("https://www.youtube.com/results?search_query=$query")))
     }) { Text("جست‌وجوی ویدئوی آموزشی") }
    },
    dismissButton={TextButton(onClick={selectedExercise=null}) { Text("بستن") }}
   )
  }
 }
}

@Composable
private fun MealLine(label:String,value:String) {
 Column(verticalArrangement=Arrangement.spacedBy(2.dp)) {
  Text(label,color=Green,fontWeight=FontWeight.SemiBold,fontSize=12.sp)
  Text(value,color=Color.White,fontSize=13.sp)
 }
}

@Composable
private fun Detail(title:String,value:String) {
 Column(verticalArrangement=Arrangement.spacedBy(3.dp)) {
  Text(title,color=Green,fontWeight=FontWeight.SemiBold,fontSize=13.sp)
  Text(value,color=Color.White,fontSize=13.sp)
 }
}

@Composable
private fun MetricField(label:String,value:String,onValue:(String)->Unit) {
 OutlinedTextField(value=value,onValueChange=onValue,label={Text(label)},keyboardOptions=KeyboardOptions(keyboardType=KeyboardType.Decimal),singleLine=true,modifier=Modifier.fillMaxWidth().padding(vertical=5.dp))
}

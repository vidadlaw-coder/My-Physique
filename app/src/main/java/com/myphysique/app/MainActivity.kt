package com.myphysique.app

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

private val Background = Color(0xFF101411)
private val SurfaceDark = Color(0xFF1B241E)
private val Green = Color(0xFF6FA36B)
private val Muted = Color(0xFFAAB5AC)

data class Exercise(val name: String, val sets: String, val reps: String, val note: String = "")
private val plans = listOf(
 "روز اول · سینه و بازو" to listOf(Exercise("شنا معمولی","3","8–15"), Exercise("شنا دست جمع","3","6–12","برای پشت بازو؛ در صورت سختی روی زانو"), Exercise("شنا پای بالا","3","6–12"), Exercise("جلو بازو ایزومتریک با حوله","3","20–30 ثانیه"), Exercise("پلانک","3","30–45 ثانیه")),
 "روز دوم · پا و میان‌تنه" to listOf(Exercise("اسکوات","4","12–20"), Exercise("لانج معکوس","3","10 هر پا"), Exercise("پل باسن","3","15–20"), Exercise("ساق پا ایستاده","4","15–25"), Exercise("ددباگ","3","10 هر سمت")),
 "روز سوم · شانه و کل بدن" to listOf(Exercise("پایک پوش‌آپ","3","6–12"), Exercise("شنا معمولی با مکث","3","8–12"), Exercise("اسکوات مکث‌دار","3","12–15"), Exercise("سوپرمن","3","12–15"), Exercise("ساید پلانک","3","20–30 ثانیه هر سمت"))
)

class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { MyPhysiqueApp() } }
}

@Composable
fun MyPhysiqueApp() {
 val context = LocalContext.current
 val prefs = remember { context.getSharedPreferences("my_physique", 0) }
 var tab by remember { mutableIntStateOf(0) }
 var day by remember { mutableIntStateOf(0) }
 var checked by remember { mutableStateOf(prefs.getStringSet("checked", emptySet())?.toSet() ?: emptySet()) }
 var seconds by remember { mutableIntStateOf(0) }
 var running by remember { mutableStateOf(false) }
 var weight by remember { mutableStateOf(prefs.getString("weight", "") ?: "") }
 var arm by remember { mutableStateOf(prefs.getString("arm", "") ?: "") }
 var chest by remember { mutableStateOf(prefs.getString("chest", "") ?: "") }
 var waist by remember { mutableStateOf(prefs.getString("waist", "") ?: "") }

 LaunchedEffect(running, seconds) {
  if (running && seconds > 0) { delay(1000); seconds -= 1 } else if (seconds == 0) running = false
 }
 MaterialTheme(colorScheme = darkColorScheme(primary=Green, background=Background, surface=SurfaceDark, onBackground=Color.White, onSurface=Color.White)) {
  Scaffold(containerColor=Background, bottomBar={
   NavigationBar(containerColor=SurfaceDark) {
    NavigationBarItem(selected=tab==0,onClick={tab=0},icon={Icon(Icons.Default.FitnessCenter,null)},label={Text("تمرین")})
    NavigationBarItem(selected=tab==1,onClick={tab=1},icon={Icon(Icons.Default.Timer,null)},label={Text("استراحت")})
    NavigationBarItem(selected=tab==2,onClick={tab=2},icon={Icon(Icons.Default.ShowChart,null)},label={Text("پیشرفت")})
   }
  }) { padding ->
   Column(Modifier.fillMaxSize().padding(padding).padding(horizontal=18.dp)) {
    Spacer(Modifier.height(18.dp))
    Text("MY PHYSIQUE",color=Green,fontSize=13.sp,fontWeight=FontWeight.Bold,letterSpacing=3.sp)
    Text(when(tab){0->"برنامه تمرینی";1->"زمان استراحت";else->"اندازه‌گیری پیشرفت"},fontSize=27.sp,fontWeight=FontWeight.Bold)
    Spacer(Modifier.height(16.dp))
    when(tab) {
     0 -> {
      Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) { plans.forEachIndexed { index,item -> FilterChip(selected=day==index,onClick={day=index},label={Text("روز \${index+1}")}) } }
      Spacer(Modifier.height(10.dp))
      Text(plans[day].first,color=Green,fontWeight=FontWeight.SemiBold,fontSize=18.sp)
      Text("قبل از شروع ۵ تا ۸ دقیقه گرم کن؛ بین ست‌ها ۶۰ تا ۱۲۰ ثانیه استراحت کن.",color=Muted,fontSize=12.sp)
      Spacer(Modifier.height(10.dp))
      LazyColumn(verticalArrangement=Arrangement.spacedBy(9.dp)) {
       items(plans[day].second) { exercise ->
        val key = "$day:\${exercise.name}"
        Card(colors=CardDefaults.cardColors(containerColor=SurfaceDark),shape=RoundedCornerShape(16.dp)) {
         Row(Modifier.fillMaxWidth().padding(13.dp),verticalAlignment=Alignment.CenterVertically) {
          Checkbox(checked=key in checked,onCheckedChange={ value -> checked=if(value) checked+key else checked-key; prefs.edit().putStringSet("checked",checked).apply() })
          Column(Modifier.weight(1f)) {
           Text(exercise.name,fontWeight=FontWeight.SemiBold)
           Text("\${exercise.sets} ست  ·  \${exercise.reps}",color=Green,fontSize=12.sp)
           if(exercise.note.isNotBlank()) Text(exercise.note,color=Muted,fontSize=11.sp)
          }
         }
        }
       }
       item { Text("تمرین را با کنترل و دامنه حرکتی مناسب انجام بده؛ اگر درد تیز داشتی متوقف شو.",color=Muted,fontSize=12.sp); Spacer(Modifier.height(12.dp)) }
      }
     }
     1 -> {
      Spacer(Modifier.height(30.dp))
      Card(colors=CardDefaults.cardColors(containerColor=SurfaceDark),shape=RoundedCornerShape(22.dp)) {
       Column(Modifier.fillMaxWidth().padding(24.dp),horizontalAlignment=Alignment.CenterHorizontally) {
        Text("زمان باقی‌مانده",color=Muted)
        Text("%02d:%02d".format(seconds/60,seconds%60),fontSize=54.sp,fontWeight=FontWeight.Bold,color=Green)
        Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) { listOf(30,60,90,120).forEach { value -> OutlinedButton(onClick={seconds=value;running=false}) { Text("\${value}s") } } }
        Spacer(Modifier.height(12.dp))
        Button(onClick={if(seconds==0) seconds=60;running=!running}) { Text(if(running) "توقف" else "شروع") }
        TextButton(onClick={running=false;seconds=0}) { Text("بازنشانی") }
       }
      }
     }
     else -> {
      Text("اندازه‌ها را با واحد ثابت ثبت کن و هر ۲ تا ۴ هفته مقایسه کن.",color=Muted,fontSize=13.sp)
      Spacer(Modifier.height(14.dp))
      MetricField("وزن (کیلوگرم)",weight) { weight=it;prefs.edit().putString("weight",it).apply() }
      MetricField("دور بازو (سانتی‌متر)",arm) { arm=it;prefs.edit().putString("arm",it).apply() }
      MetricField("دور سینه (سانتی‌متر)",chest) { chest=it;prefs.edit().putString("chest",it).apply() }
      MetricField("دور کمر (سانتی‌متر)",waist) { waist=it;prefs.edit().putString("waist",it).apply() }
      Spacer(Modifier.height(12.dp))
      Text("اطلاعات فقط روی همین دستگاه ذخیره می‌شود.",color=Muted,fontSize=12.sp)
     }
    }
   }
  }
 }
}

@Composable
private fun MetricField(label:String,value:String,onValue:(String)->Unit) {
 OutlinedTextField(value=value,onValueChange=onValue,label={Text(label)},keyboardOptions=KeyboardOptions(keyboardType=KeyboardType.Decimal),singleLine=true,modifier=Modifier.fillMaxWidth().padding(vertical=5.dp))
}

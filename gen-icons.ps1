$ErrorActionPreference = "Continue"
$outdir = "C:\Users\Administrator\Desktop\khatwa-android/app/src/main/res/drawable"
New-Item -ItemType Directory -Force -Path $outdir | Out-Null

# name -> [path data, type(fill|stroke), strokeWidth]
$icons = @{
  "ic_mark" = @("M19.5 18h6.5v10h-6.5z M12.75 12h6.5v16h-6.5z M6 5h6.5v23H6z", "fill", 0)
  "ic_walk" = @("M13.4 2.5a1.9 1.9 0 1 0 0 3.8 1.9 1.9 0 0 0 0-3.8 M11.2 8.4 8.8 12.6l2.4 3v4.9 M11.2 8.4 15 11l2 4.4 M8.8 12.6 5.6 13 M11.2 15.6l4.2 1.7", "stroke", 1.8)
  "ic_drop" = @("M12 3.2c3.1 3.6 5.6 6.3 5.6 9.5a5.6 5.6 0 0 1-11.2 0c0-3.2 2.5-5.9 5.6-9.5z M9.3 13.7a2.8 2.8 0 0 0 2.7 2.8", "stroke", 1.8)
  "ic_stretch" = @("M12 2.5a1.9 1.9 0 1 0 0 3.8 1.9 1.9 0 0 0 0-3.8 M12 8.2v5.2 M12 8.6l-3.8-3.4 M12 8.6l3.8-3.4 M12 13.4l-3.4 6.4 M12 13.4l3.4 6.4", "stroke", 1.8)
  "ic_moon" = @("M19.8 14.4a8.2 8.2 0 1 0-10.2-10.2 8.2 8.2 0 0 0 10.2 10.2z M17 4.2v2.6 M15.7 5.5h2.6", "stroke", 1.8)
  "ic_home" = @("M4 10.6l8-6.6 8 6.6 M6 9.4v10.6h12V9.4 M10 20v-5h4v5", "stroke", 1.8)
  "ic_chart" = @("M4 20v-6 M10 20V9 M16 20V4 M21 20H3", "stroke", 1.8)
  "ic_target" = @("M12 12a8 8 0 1 0 0-16 8 8 0 0 0 0 16z M12 12a3.6 3.6 0 1 0 0-7.2 3.6 3.6 0 0 0 0 7.2z M12 12a0.6 0.6 0 1 0 0-1.2 0.6 0.6 0 0 0 0 1.2z", "fill", 0)
  "ic_plus" = @("M12 5v14 M5 12h14", "stroke", 1.8)
  "ic_check" = @("m5 12.6 4.4 4.4 9.5-10.2", "stroke", 2.4)
  "ic_bell" = @("M6.2 10.2a5.8 5.8 0 1 1 11.6 0c0 4 1.6 5.3 1.6 5.3H4.6s1.6-1.3 1.6-5.3z M10.1 19a2.1 2.1 0 1 0 3.8 0 2.1 2.1 0 0 0-3.8 0z", "stroke", 1.8)
  "ic_calendar" = @("M3.5 5.2h17v15.3H3.5z M3.5 10h17 M8.2 3.2v4 M15.8 3.2v4", "stroke", 1.8)
  "ic_clock" = @("M12 3.4a8.6 8.6 0 1 0 0 17.2 8.6 8.6 0 0 0 0-17.2z M12 7.4v4.6l3.2 2", "stroke", 1.8)
  "ic_flame" = @("M12.4 3c1.2 3 4.6 4.7 4.6 8.9a5 5 0 1 1-10 0c0-1.7.7-3 1.5-4 .2 1.9 1.1 2.7 2.1 2.9 0-2.6-.1-5.1 1.8-7.8z", "fill", 0)
  "ic_chev_right" = @("m9.5 5.5 6.5 6.5-6.5 6.5", "stroke", 1.8)
  "ic_chev_left" = @("m14.5 5.5-6.5 6.5 6.5 6.5", "stroke", 1.8)
  "ic_arrow_left" = @("M19 12H5 M11 6l-6 6 6 6", "stroke", 1.8)
  "ic_arrow_up" = @("M12 19V5 M6 11l6-6 6 6", "stroke", 1.8)
  "ic_spark" = @("M12 2.8c.7 5.1 3.3 7.7 8.4 8.4-5.1.7-7.7 3.3-8.4 8.4-.7-5.1-3.3-7.7-8.4-8.4 5.1-.7 7.7-3.3 8.4-8.4z", "fill", 0)
  "ic_reset" = @("M4.5 12a7.5 7.5 0 1 0 2.3-5.4 M4 4.8v4h4", "stroke", 1.8)
  "ic_cup" = @("M5 8.5h11v5.2a5 5 0 1 1-10 0V8.5z M16 10h1.6a2.6 2.6 0 1 1 0 5.2H16z M8 3.5v2 M12 3.5v2", "stroke", 1.8)
  "ic_book" = @("M4 5.2c2.8-.8 5.5-.4 8 1.2 2.5-1.6 5.2-2 8-1.2v13c-2.8-.8-5.5-.4-8 1.2-2.5-1.6-5.2-2-8-1.2v-13z M12 6.4v13", "stroke", 1.8)
  "ic_phone_off" = @("M6.5 3h11v18H6.5z M4 4l16 16", "stroke", 1.8)
  "ic_breath" = @("M3.5 9.2c2.4 0 2.4-2.4 4.8-2.4s2.4 2.4 4.8 2.4 2.4-2.4 4.8-2.4 2.4 2.4 2.6 2.4 M3.5 15c2.4 0 2.4-2.4 4.8-2.4s2.4 2.4 4.8 2.4 2.4-2.4 4.8-2.4 2.4 2.4 2.6 2.4", "stroke", 1.8)
  "ic_pencil" = @("m5 19 .9-4.2 10.7 10.7-4.2.9z M14.8 5.9l3.3 3.3", "stroke", 1.8)
  "ic_share" = @("M6 12a2.4 2.4 0 1 0 0-4.8 2.4 2.4 0 0 0 0 4.8z M17.5 5.8a2.4 2.4 0 1 0 0-4.8 2.4 2.4 0 0 0 0 4.8z M17.5 18.2a2.4 2.4 0 1 0 0-4.8 2.4 2.4 0 0 0 0 4.8z M8.2 10.9l7.1-3.9 M8.2 13.1l7.1 3.9", "stroke", 1.8)
  "ic_more" = @("M5.5 12a1 1 0 1 0 0-2 1 1 0 0 0 0 2z M12 12a1 1 0 1 0 0-2 1 1 0 0 0 0 2z M18.5 12a1 1 0 1 0 0-2 1 1 0 0 0 0 2z", "fill", 0)
  "ic_chev_down" = @("m5.5 9.5 6.5 6.5 6.5-6.5", "stroke", 1.8)
  "ic_shoe" = @("M4 15.5V8.2c2.4.2 3.6 2.1 6 2.1 1.5 0 2.7-.8 2.7-2.2 2.3 3.1 4.6 4.7 7.3 5.4v2H4z M4 17.8h16 M9.8 10.7l1.5 1.6 M13 12.6l1.4 1.5", "stroke", 1.8)
  "ic_bottle" = @("M9.5 3.2h5 M10 3.2v3.2c-1.8 1-2.8 2.2-2.8 4.4v7.6a2.4 2.4 0 0 0 4.8 0v-7.6c0-2.2-1-3.4-2.8-4.4V3.2 M7.2 13.4h9.6", "stroke", 1.8)
  "ic_sun" = @("M12 8a4 4 0 1 0 0 8 4 4 0 0 0 0-8z M12 2.5v2.2 M12 19.3v2.2 M2.5 12h2.2 M19.3 12h2.2 M5.3 5.3l1.6 1.6 M17.1 17.1l1.6 1.6 M18.7 5.3l-1.6 1.6 M6.9 17.1l-1.6 1.6", "stroke", 1.8)
}

$esc = [System.Security.SecurityElement]::Escape
foreach ($name in $icons.Keys) {
  $data = $icons[$name]
  $pathData = $data[0]
  $type = $data[1]
  $sw = [float]$data[2]
  $sb = New-Object System.Text.StringBuilder
  $sb.Append("<?xml version=""1.0"" encoding=""utf-8""?>") | Out-Null
  $sb.Append("<vector xmlns:android=""http://schemas.android.com/apk/res/android""") | Out-Null
  $sb.Append("    android:width=""24dp""") | Out-Null
  $sb.Append("    android:height=""24dp""") | Out-Null
  $sb.Append("    android:viewportWidth=""24""") | Out-Null
  $sb.Append("    android:viewportHeight=""24""") | Out-Null
  $sb.Append("    android:tint=""#000000"">") | Out-Null
  if ($type -eq "fill") {
    $sb.Append("    <path") | Out-Null
    $sb.Append("        android:fillColor=""#000000""") | Out-Null
    $sb.Append("        android:pathData=""$pathData"" />") | Out-Null
  } else {
    $sb.Append("    <group") | Out-Null
    $sb.Append("        android:pivotX=""12""") | Out-Null
    $sb.Append("        android:pivotY=""12"">") | Out-Null
    $sb.Append("        <path") | Out-Null
    $sb.Append("            android:strokeColor=""#000000""") | Out-Null
    $sb.Append("            android:strokeWidth=""$sw""") | Out-Null
    $sb.Append("            android:strokeLineCap=""round""") | Out-Null
    $sb.Append("            android:strokeLineJoin=""round""") | Out-Null
    $sb.Append("            android:fillColor=""#00000000""") | Out-Null
    $sb.Append("            android:pathData=""$pathData"" />") | Out-Null
    $sb.Append("    </group>") | Out-Null
  }
  $sb.Append("</vector>") | Out-Null
  [System.IO.File]::WriteAllText((Join-Path $outdir "$name.xml"), $sb.ToString(), [System.Text.UTF8Encoding]::new($false))
  "wrote $name.xml"
}
"done. files: " + (Get-ChildItem $outdir -Filter *.xml | Measure-Object).Count

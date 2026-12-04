# أذكار ومواقيت الصلاة

تطبيق أندرويد.

## البناء
الريبو فيه GitHub Actions جاهز: افتح Actions ← build ← Run workflow،
وبعد ما يخلص نزّل الـ artifact `app-release-apk`.

البناء release مع R8 و shrinkResources، متوقّع على التطبيقات البسيطة دي،
عشان الـAPK يطلع صغير. محليًا: `gradle assembleRelease`.

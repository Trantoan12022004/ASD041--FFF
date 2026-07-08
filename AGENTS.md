# AGENTS.md — FFF Diamond (Guide & Rewards App)

## 1. Tổng quan sản phẩm

Ứng dụng hướng dẫn/tiện ích (Guide App) dạng "FFF Diamond": cung cấp tips nhận diamond, danh mục vật phẩm (Emotes, Pets, Bundles, Weapons, Vehicles, Diamond Character, Parachutes), công cụ tính toán quy đổi diamond sang tiền, onboarding chọn ngôn ngữ, và màn hình cài đặt (ngôn ngữ, đánh giá, chia sẻ, chính sách bảo mật). App có tích hợp quảng cáo (banner/native ads) và popup đánh giá (rate us).

**Đây là app dạng content/guide + tiện ích, không có backend phức tạp** — phần lớn dữ liệu là tĩnh (bundled trong app), trừ khi về sau cần đồng bộ nội dung từ server.

## 2. Design System (theo Figma)

- **Theme**: Dark mode duy nhất (nền gần đen `#000000`–`#0D0D0D`, gradient tím-xanh navy ở background các màn hình chính)
- **Primary color – "Quantum Purple"**: dùng đúng bảng tone đã export (Tone 0 → Tone 100), map vào `Color.kt` làm design tokens, KHÔNG tự chế màu mới:
    - Tone 40 `#6718DD`, Tone 50 `#8147F1`, Tone 60 `#9C73FF`, Tone 70 `#B79BFF`, Tone 80 `#D2BCFF`, Tone 90 `#ECDFFF`
    - Dark surfaces: Tone 5 `#14002D`, Tone 10 `#22004A`, Tone 20 `#3A0078`, Tone 25 `#460091`
- **Typography**: hệ thống Display/Heading/Body theo style Typography_Display đã cung cấp — khai báo `Type.kt` với các cấp bậc rõ ràng (Display, Headline, Title, Body, Label), không hard-code `fontSize` rải rác trong code.
- **Components dùng lại nhiều lần (bắt buộc tách thành custom View / style XML riêng, dùng chung qua `<include>` hoặc custom View class)**:
    - `AppButton` (kế thừa `MaterialButton` hoặc style riêng trong `styles.xml`): có 3 trạng thái (filled sáng/tím nhạt, outline viền, disabled) và 2 layout (icon trước label / icon sau label) — dùng `selector` drawable cho background theo state
    - `AppSwitch`: dạng "3D switch" bo tròn — custom `SwitchCompat` với `thumbTint`/`trackTint` theo state-list drawable (bật: xanh cyan `#3DD8FF`, tắt: xám)
    - `AppRadioButton`: custom `RadioButton` với `buttonDrawable` trỏ tới state-list từ asset `radio_button_unchecked`/`checked` (không dùng RadioButton mặc định của Material)
    - `AppTextField` (bọc `TextInputLayout` + `TextInputEditText` qua `include` layout riêng): có nhiều biến thể — có/không icon info, có/không nút clear (X), có Label phía trên, có Support text phía dưới, và trạng thái error (đổi màu viền đỏ qua `app:boxStrokeErrorColor`)
    - Item danh mục (Home) trong `item_category.xml`: icon/ảnh bên trái + title + description + mũi tên điều hướng bên phải, dùng cho `RecyclerView` của Home

## 3. Kiến trúc & Công nghệ đề xuất

| Hạng mục | Đề xuất | Lý do |
|---|---|---|
| Ngôn ngữ | Kotlin | Chuẩn Android hiện tại |
| UI Toolkit | **XML (Android View system)** | Bạn thành thạo XML hơn, tốc độ triển khai và debug sẽ nhanh hơn |
| Kiến trúc | MVVM + Clean Architecture (data / domain / presentation) | Tách rõ Calculator logic, Content list, Settings |
| DI | Hilt | Chuẩn, tích hợp tốt với ViewModel + Fragment (`by viewModels()`) |
| Điều hướng | Navigation Component (Fragment-based, single-Activity) | Phù hợp luồng: Splash → Onboarding → Permission → Home → Detail, dùng NavGraph + SafeArgs để truyền dữ liệu giữa Fragment |
| List/RecyclerView | RecyclerView + ListAdapter (DiffUtil) | Cho danh sách Emotes, Tips, Weapons... hiệu năng tốt, dễ update khi đổi ngôn ngữ |
| View Binding | **ViewBinding** (bật `viewBinding = true` trong Gradle) | Truy cập view an toàn, tránh `findViewById`, không dùng Kotlin Synthetics (đã deprecated) |
| Local storage | **DataStore (Preferences)** | Lưu: ngôn ngữ đã chọn, đã xem onboarding chưa, trạng thái permission, cờ đã rate hay chưa |
| Nội dung tĩnh (Emotes, Tips, Weapons...) | Bundle sẵn dạng JSON trong `assets/` + parse bằng `kotlinx.serialization` | Không cần backend, tải nhanh, dễ cập nhật thủ công |
| Ảnh | Glide | Chuẩn cho XML/View system, cache tốt, dễ dùng qua `Glide.with(...).load(...)` trong `BindingAdapter` |
| Đa ngôn ngữ | Android per-app language (`AppCompatDelegate.setApplicationLocales`) + `res/values-xx/strings.xml` cho từng ngôn ngữ trong màn "Choose language" | Đúng chuẩn Android 13+, không cần restart Activity thủ công |
| Splash Screen | `androidx.core:core-splashscreen` | Khớp màn hình Splash logo trắng giữa nền gradient |
| Quảng cáo | **Google AdMob (Google Mobile Ads SDK)** — banner + native ad cho các placeholder quảng cáo (StreamYard/Lazada mockup) | Chuẩn ngành cho app dạng guide/utility kiếm doanh thu qua ads |
| Đánh giá app | Google Play **In-App Review API** (`com.google.android.play:review`) | Đúng với popup "Rate us" xuất hiện trong luồng Exit App |
| Chia sẻ | `Intent.ACTION_SEND` | Cho nút Share trong Settings |
| Testing | JUnit + Turbine (Flow testing) cho Calculator/ViewModel | Logic quy đổi diamond cần test kỹ số liệu |

> Lưu ý: Nếu về sau cần đồng bộ nội dung (tips mới, banner ads config) từ xa mà không cần update app, có thể cân nhắc thêm **Firebase Remote Config** — nhưng ở giai đoạn đầu không bắt buộc.

## 4. Cấu trúc thư mục đề xuất

```
app/
 ├─ data/
 │   ├─ local/          (DataStore, JSON assets loader)
 │   └─ repository/
 ├─ domain/
 │   ├─ model/           (Emote, DiamondTip, Weapon, GuideCategory...)
 │   └─ usecase/         (CalculateDiamondPriceUseCase, ...)
 ├─ presentation/
 │   ├─ splash/          (SplashActivity/Fragment)
 │   ├─ onboarding/      (Language, Intro ViewPager2, Permission)
 │   ├─ home/            (HomeFragment + CategoryAdapter)
 │   ├─ guide/           (Emotes/Weapons/Vehicles/Pets/Bundles — Fragment + Adapter riêng từng loại)
 │   ├─ calculator/
 │   ├─ settings/
 │   └─ common/          (BaseFragment, BindingAdapters dùng chung)
 └─ res/
     ├─ layout/          (activity_*.xml, fragment_*.xml, item_*.xml)
     ├─ drawable/        (custom shape cho button/switch/radio theo design system)
     ├─ values/          (colors.xml — map đúng bảng "Quantum Purple", themes.xml, styles.xml, dimens.xml)
     ├─ values-hi, values-es, values-fr...  (đa ngôn ngữ theo màn "Choose language")
     └─ font/            (font family theo Typography_Display)
```

## 5. Coding style

- Tên biến/hàm bằng tiếng Anh, comment có thể tiếng Việt.
- ViewModel không chứa Context/View (dùng `AndroidViewEntity`/Application Context qua Hilt nếu thật sự cần, tránh giữ reference Activity/Fragment).
- Mọi màn hình dùng chung 1 layout `toolbar_common.xml` (`<include>`) dạng back-icon + title + settings-icon (giống mẫu Emotes/Diamond Tips & Tricks), nền tối set qua `themes.xml`.
- Component UI dùng lại (button, switch, text field, radio, item category) **bắt buộc** đặt trong `res/layout` dạng `<include>` hoặc custom View riêng, không copy-paste XML trực tiếp vào từng màn hình.
- Xử lý lỗi/loading qua sealed class `UiState` (Loading/Success/Error) quan sát bằng `LiveData`/`StateFlow` + `viewLifecycleOwner`, không dùng nullable rải rác.
- Dùng `ViewBinding`, tuyệt đối không dùng `findViewById` trực tiếp trong Fragment/Activity.

## 6. Việc cần làm khi tạo màn hình mới

- Tạo đủ: `XFragment.kt` (hoặc `XActivity.kt`) + `fragment_x.xml` + `XViewModel.kt` + `XUiState.kt`
- Ưu tiên tái sử dụng layout `item_category.xml`, style `AppButton`, `AppTextField` đã có sẵn
- Áp đúng token màu/typography trong `res/values/colors.xml`, `themes.xml`, không hard-code hex màu trong layout

## 7. Không được làm

- Không tự ý thêm thư viện ngoài scope trên mà không hỏi
- Không hard-code chuỗi tiếng Anh/Việt trực tiếp trong layout XML — luôn qua `@string/...`
- Không dùng Material RadioButton/Switch mặc định — phải dùng component custom theo design
- Không dùng Kotlin Synthetics (`kotlinx.android.synthetic`) — đã deprecated, bắt buộc dùng ViewBinding
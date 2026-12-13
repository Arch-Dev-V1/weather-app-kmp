// swift-tools-version:5.9
import PackageDescription

let package = Package(
    name: "SharedLogic",
    platforms: [.iOS(.v15)],
    products: [
        .library(name: "SharedLogic", targets: ["SharedLogic"])
    ],
    targets: [
        .binaryTarget(
            name: "SharedLogic",
            url: "https://github.com/Arch-Dev-V1/weather-app-kmp/releases/download/1.0.5/SharedLogic.xcframework.zip",
            checksum: "8b6300d3a530308c24115849db40e11113f8898fa84ac0df491bdd37b52e3142"
        )
    ]
)

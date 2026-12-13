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
            url: "https://github.com{REPO}/releases/download/1.0.4/SharedLogic.xcframework.zip",
            checksum: "e5cf15b53f318541727c0f8782c9a80aeb9a6f15d231c8d0a42ce499c9c173be"
        )
    ]
)

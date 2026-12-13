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
            url: "https://github.com",
            checksum: "372819eb0a50d1332c9d1c1fab932a4a9a3aedbfedca91a26cb899711097b0c1"
        )
    ]
)

SUMMARY = "ESME packagegroup"
DESCRIPTION = "Packages developpes dans le cadre du TP ESME A3S"
LICENSE = "MIT"

inherit packagegroup

PACKAGES = "${PN} ${PN}-utils"

RDEPENDS:${PN}-utils = "esme-gpio-toggle"
RDEPENDS:${PN} = "${PN}-utils"

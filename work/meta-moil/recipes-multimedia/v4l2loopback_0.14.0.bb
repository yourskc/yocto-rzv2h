SUMMARY = "A kernel module to create V4L2 loopback devices"
DESCRIPTION = "v4l2loopback is a kernel module that creates V4L2 loopback devices"
HOMEPAGE = "https://github.com/umlaeute/v4l2loopback"
SECTION = "kernel/modules"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://COPYING;md5=b234ee4d69f5fce4486a80fdaf4a4263"

PV = "0.14.0"

SRC_URI = "git://github.com/umlaeute/v4l2loopback.git;protocol=https;branch=main"
SRCREV = "60a0315c6db154597dc733ea42139cf159644a7a"

S = "${WORKDIR}/git"

inherit module

DEPENDS += "help2man-native"

# Specify kernel build directory
EXTRA_OEMAKE += "KERNEL_DIR=${STAGING_KERNEL_DIR}"
# Use standard prefix (usually /usr in Yocto)
EXTRA_OEMAKE += "PREFIX=${prefix}"
# Set default number of devices
EXTRA_OEMAKE += "MODULE_OPTIONS=devices=2"

# Override the install function to handle both kernel module and utils
do_install() {
    # Install kernel module
    oe_runmake INSTALL_MOD_PATH=${D} modules_install
    
    # Install utilities, man pages, and headers
    oe_runmake DESTDIR=${D} PREFIX=${prefix} install-utils install-man install-headers
}

# Define package splits
PACKAGES =+ "${PN}-utils ${PN}-dev"

# Assign files to the appropriate packages
FILES:${PN} = "${nonarch_base_libdir}/modules"
FILES:${PN}-utils = "${bindir}/v4l2loopback-ctl"
FILES:${PN}-dev = "${includedir}"
FILES:${PN}-doc = "${mandir}"

# Define runtime dependencies for utilities
RDEPENDS:${PN}-utils += " \
    gstreamer1.0 \
    gstreamer1.0-plugins-base \
    gstreamer1.0-plugins-good \
    sudo \
    v4l-utils \
"

# Make the utils package suggest the kernel module
RSUGGESTS:${PN}-utils += "${PN}"

# Add metadata for package manager
RPROVIDES:${PN} += "kernel-module-v4l2loopback"

# Add kernel module autoload information if needed
KERNEL_MODULE_AUTOLOAD += "v4l2loopback"

# Optional: set module parameters for autoloading
# KERNEL_MODULE_PROBECONF += "v4l2loopback"
# module_conf_v4l2loopback = "options v4l2loopback devices=2"

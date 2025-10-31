# Remove the original git source from renesas-rcar
SRC_URI_remove = "gitsm://github.com/renesas-rcar/gst-plugins-bad.git;branch=RCAR-GEN3e/1.16.3;name=base"

# Add your git source
SRC_URI_append = " \
    gitsm://github.com/yourskc/gst-plugins-bad.git;branch=RCAR-GEN3e/1.16.3;name=base \
"

# Update commit hash
SRCREV_base = "fe11429f6f2d278b4f5ad9b744954cc43633b5fa"

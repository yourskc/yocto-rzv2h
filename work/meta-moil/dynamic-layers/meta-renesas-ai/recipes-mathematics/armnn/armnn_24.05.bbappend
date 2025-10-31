# armnn_24.05.bbappend
SRC_URI:remove = "git://github.com/ARM-software/armnn.git;name=armnn;branch="branches/armnn_${ARM_NN_GIT_BRANCH_VERSION}";protocol=https"

SRC_URI:prepend = "git://github.com/ARM-software/armnn.git;name=armnn;branch=branches/armnn_${ARM_NN_GIT_BRANCH_VERSION};protocol=https"
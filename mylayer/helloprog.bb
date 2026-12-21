PN = "helloprog"
PV = "1"

inherit base

THISDIR := "${@os.path.dirname(d.getVar('FILE'))}"

FILESPATH := "${THISDIR}/files"

SRC_URI = "file://helloprog.c"

do_compile() {
	gcc "${WORKDIR}/helloprog.c" -o "${WORKDIR}/helloprog"
}

addtask compile after do_unpack



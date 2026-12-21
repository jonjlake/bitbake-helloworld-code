DESCRIPTION = "Prints Hello World"
PN = 'printhello'
PV = '1'

# This will make sure the task runs every time 
do_build[nostamp] = "1"

python do_build() {
    bb.plain("*****************");
    bb.plain("*               *");
    bb.plain("* Hello, World! *");
    bb.plain("*               *");
    bb.plain("*****************");
}


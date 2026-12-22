python do_fetch() {
    import bb.fetch2

    urls = (d.getVar("SRC_URI") or "").split()

    fetcher = bb.fetch2.Fetch(urls, d)
    fetcher.download()
}

python do_unpack() {
    import bb.fetch2

    urls = (d.getVar("SRC_URI") or "").split()

    fetcher = bb.fetch2.Fetch(urls, d)
    fetcher.unpack(d.getVar("WORKDIR"))
}

addtask build
addtask unpack after do_fetch 


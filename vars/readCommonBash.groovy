def call(String key = 'maintainer') {
  def matcher = readFile('common.bash') =~ (key + '="(.+)"')
  matcher ? matcher[0][1] : 'null'
}
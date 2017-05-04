import edu.internet2.jenkins.DockerBuild

def call(env){
  
  def content = readFile 'common.bash'

  Properties properties = new Properties()
  InputStream is = new ByteArrayInputStream(content.getBytes());
  properties.load(is)
  
  build = new DockerBuild(this, env, properties)
  echo build.maintainer()
  echo build.imagename()
  echo build.tag()
  build
}